package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class UT1 extends AbstractC7979tg1 {
    public final /* synthetic */ int c = 1;
    public final Context d;

    public UT1(Context context, int i, int i2) {
        super(i, i2);
        this.d = context;
    }

    @Override // defpackage.AbstractC7979tg1
    public final void a(C7715sh0 c7715sh0) {
        switch (this.c) {
            case 0:
                if (this.b >= 10) {
                    c7715sh0.y(new Object[]{"reschedule_needed", 1});
                    return;
                } else {
                    this.d.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
                    return;
                }
            default:
                c7715sh0.w("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                Context context = this.d;
                SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
                if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
                    long j = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
                    long j2 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
                    c7715sh0.c();
                    try {
                        c7715sh0.y(new Object[]{"last_cancel_all_time_ms", Long.valueOf(j)});
                        c7715sh0.y(new Object[]{"reschedule_needed", Long.valueOf(j2)});
                        sharedPreferences.edit().clear().apply();
                        c7715sh0.Q();
                        c7715sh0.m();
                    } catch (Throwable th) {
                        c7715sh0.m();
                        throw th;
                    }
                }
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("androidx.work.util.id", 0);
                if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
                    int i = sharedPreferences2.getInt("next_job_scheduler_id", 0);
                    int i2 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
                    c7715sh0.c();
                    try {
                        c7715sh0.y(new Object[]{"next_job_scheduler_id", Integer.valueOf(i)});
                        c7715sh0.y(new Object[]{"next_alarm_manager_id", Integer.valueOf(i2)});
                        sharedPreferences2.edit().clear().apply();
                        c7715sh0.Q();
                        return;
                    } finally {
                        c7715sh0.m();
                    }
                }
                return;
        }
    }

    public UT1(Context context) {
        super(9, 10);
        this.d = context;
    }
}
