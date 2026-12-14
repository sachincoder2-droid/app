package com.getmaya.android.scheduled;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.getmaya.android.core.MayaForegroundService;
import defpackage.AbstractC0094Ax;
import defpackage.AbstractC3806e6;
import defpackage.GD0;
import java.io.File;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/scheduled/TaskWakeActivity;", "Landroid/app/Activity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
public final class TaskWakeActivity extends Activity {
    public static volatile long O;
    public static final /* synthetic */ int P = 0;

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT < 27) {
            getWindow().addFlags(2621440);
        } else {
            setShowWhenLocked(true);
            setTurnScreenOn(true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    @Override // android.app.Activity
    public final void onResume() {
        boolean z;
        super.onResume();
        Intent intent = getIntent();
        long longExtra = intent != null ? intent.getLongExtra("task_id", 0L) : 0L;
        Intent intent2 = getIntent();
        if (intent2 != null) {
            z = intent2.getBooleanExtra("task_tap", false);
        }
        if (longExtra > 0) {
            O = longExtra;
            File file = AbstractC3806e6.a;
            AbstractC0094Ax.y(AbstractC0094Ax.l("TASK front id=", longExtra, " ", z ? "tap" : "alarm"), ": starting with an activity in front");
            GD0 gd0 = MayaForegroundService.T5;
            GD0.H(longExtra, this, z ? "tap" : "front");
        }
        finish();
        overridePendingTransition(0, 0);
    }
}
