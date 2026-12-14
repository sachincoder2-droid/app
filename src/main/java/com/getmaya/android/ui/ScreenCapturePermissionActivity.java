package com.getmaya.android.ui;

import android.content.Context;
import android.media.projection.MediaProjectionManager;
import android.os.Bundle;
import defpackage.AbstractActivityC9503zN;
import defpackage.AbstractC3806e6;
import defpackage.BG2;
import defpackage.C5482kM1;
import defpackage.EnumC4144fM1;
import defpackage.I2;
import defpackage.N2;
import defpackage.O2;
import java.io.File;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/ui/ScreenCapturePermissionActivity;", "LzN;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
public final class ScreenCapturePermissionActivity extends AbstractActivityC9503zN {
    public static final /* synthetic */ int j0 = 0;
    public final N2 i0 = k(new O2(this, 27), new I2(7));

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(BG2.i(context));
    }

    @Override // defpackage.AbstractActivityC9503zN, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C5482kM1 c5482kM1 = C5482kM1.a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        EnumC4144fM1 enumC4144fM1 = EnumC4144fM1.Q;
        EnumC4144fM1 enumC4144fM2 = EnumC4144fM1.P;
        c5482kM1.c(jCurrentTimeMillis, enumC4144fM1, enumC4144fM2);
        try {
            this.i0.f(((MediaProjectionManager) getSystemService("media_projection")).createScreenCaptureIntent());
        } catch (Exception e) {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("SCREEN consent dialog could not start: ".concat(e.getClass().getSimpleName()));
            C5482kM1.a.c(System.currentTimeMillis(), EnumC4144fM1.T, enumC4144fM2, enumC4144fM1);
            finish();
        }
    }
}
