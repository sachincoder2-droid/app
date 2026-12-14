package com.getmaya.android.ui.terminal;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import defpackage.AN;
import defpackage.AbstractActivityC9503zN;
import defpackage.BG2;
import defpackage.Bg3;
import defpackage.C1563Pa1;
import defpackage.C2276Vw2;
import defpackage.C2380Ww2;
import defpackage.C7394rV2;
import defpackage.C7662sV2;
import defpackage.Cg3;
import defpackage.JN;
import defpackage.UG2;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/ui/terminal/TerminalReelActivity;", "LzN;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
public final class TerminalReelActivity extends AbstractActivityC9503zN {
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(BG2.i(context));
    }

    @Override // defpackage.AbstractActivityC9503zN, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bg3.g(getWindow(), false);
        Window window = getWindow();
        C1563Pa1 c1563Pa1 = new C1563Pa1(getWindow().getDecorView());
        Cg3 c7662sV2 = Build.VERSION.SDK_INT >= 30 ? new C7662sV2(window, c1563Pa1) : new C7394rV2(window, c1563Pa1);
        c7662sV2.c();
        c7662sV2.i();
        getWindow().addFlags(128);
        Intent intent = getIntent();
        long longExtra = intent != null ? intent.getLongExtra("terminal_record", 0L) : 0L;
        Intent intent2 = getIntent();
        AN.a(this, new JN(new C2380Ww2(longExtra, intent2 != null ? intent2.getIntExtra("terminal_speed", 1) : 1, this, 1), true, -1073045520));
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        C2276Vw2 c2276Vw2 = C2276Vw2.a;
        C2276Vw2.f = getApplicationContext().getApplicationContext();
        C2276Vw2.p = false;
        C2276Vw2.r.s(UG2.a);
        C2276Vw2.n(getApplicationContext());
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        C2276Vw2 c2276Vw2 = C2276Vw2.a;
        C2276Vw2.f = getApplicationContext().getApplicationContext();
        C2276Vw2.p = true;
        C2276Vw2.i();
        C2276Vw2.n(getApplicationContext());
    }
}
