package br.guiafinanceiro.app;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.Calendar;

/** Agenda as notificações de avisos (contas a vencer, alertas e lembrete diário). */
public class Scheduler {
    static final String PREF = "avisos";
    static final String CHANNEL = "avisos";
    static final int DAILY_ID = 9999;

    public static void apply(Context c, String json) {
        SharedPreferences p = c.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        AlarmManager am = (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);
        int old = p.getInt("n", 0);
        for (int i = 0; i < old; i++) am.cancel(pending(c, i, null, null));
        am.cancel(pending(c, DAILY_ID, null, null));
        int n = 0;
        try {
            JSONObject o = new JSONObject(json);
            long now = System.currentTimeMillis();
            JSONArray a = o.optJSONArray("items");
            if (a != null) {
                for (int i = 0; i < a.length(); i++) {
                    JSONObject it = a.getJSONObject(i);
                    long at = it.getLong("at");
                    if (at <= now) continue;
                    am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at,
                            pending(c, n, it.optString("title"), it.optString("text")));
                    n++;
                }
            }
            int hour = o.optInt("daily", -1);
            if (hour >= 0 && hour < 24) {
                Calendar cal = Calendar.getInstance();
                cal.set(Calendar.HOUR_OF_DAY, hour);
                cal.set(Calendar.MINUTE, 0);
                cal.set(Calendar.SECOND, 0);
                if (cal.getTimeInMillis() <= now) cal.add(Calendar.DAY_OF_MONTH, 1);
                am.setInexactRepeating(AlarmManager.RTC_WAKEUP, cal.getTimeInMillis(), AlarmManager.INTERVAL_DAY,
                        pending(c, DAILY_ID, "Hora de anotar seus gastos",
                                "Registre o que você gastou hoje no Guia Financeiro."));
            }
        } catch (Exception ignored) {
        }
        p.edit().putInt("n", n).putString("json", json).apply();
    }

    static PendingIntent pending(Context c, int id, String title, String text) {
        Intent i = new Intent(c, AlarmReceiver.class);
        i.setAction("br.guiafinanceiro.AVISO." + id);
        if (title != null) {
            i.putExtra("title", title);
            i.putExtra("text", text);
        }
        return PendingIntent.getBroadcast(c, id, i,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }
}
