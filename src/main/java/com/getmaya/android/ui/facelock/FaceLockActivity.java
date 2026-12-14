package com.getmaya.android.ui.facelock;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import defpackage.AN;
import defpackage.AbstractActivityC9503zN;
import defpackage.AbstractC0546Fg;
import defpackage.AbstractC2894ag3;
import defpackage.AbstractC8011tn2;
import defpackage.BG2;
import defpackage.C5537ka0;
import defpackage.C6073ma0;
import defpackage.C9126xy1;
import defpackage.H53;
import defpackage.JN;
import defpackage.T03;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/ui/facelock/FaceLockActivity;", "LzN;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
public final class FaceLockActivity extends AbstractActivityC9503zN {
    public static final /* synthetic */ int l0 = 0;
    public final C9126xy1 i0;
    public final C9126xy1 j0;
    public boolean k0;

    public FaceLockActivity() {
        H53 h53 = H53.Y;
        this.i0 = T03.h("", h53);
        this.j0 = T03.h("", h53);
    }

    public static final void l(FaceLockActivity faceLockActivity) {
        faceLockActivity.getClass();
        try {
            faceLockActivity.startActivity(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME").addFlags(268435456));
        } catch (Throwable unused) {
        }
        faceLockActivity.finish();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(BG2.i(context));
    }

    public final String m() {
        return (String) this.i0.getValue();
    }

    public final void n(Intent intent) {
        String stringExtra = intent != null ? intent.getStringExtra("pkg") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.i0.setValue(stringExtra);
        String stringExtra2 = intent != null ? intent.getStringExtra("label") : null;
        this.j0.setValue(stringExtra2 != null ? stringExtra2 : "");
        if (AbstractC8011tn2.o(m())) {
            finish();
        }
    }

    @Override // defpackage.AbstractActivityC9503zN, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n(getIntent());
        a().a(this, new C5537ka0(this));
        AN.a(this, new JN(new C6073ma0(this, 1), true, -811746688));
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        if (!this.k0) {
            String str = AbstractC0546Fg.a;
            AbstractC0546Fg.b = null;
            AbstractC0546Fg.d = null;
        }
        super.onDestroy();
    }

    @Override // defpackage.AbstractActivityC9503zN, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        n(intent);
    }

    @Override // android.app.Activity
    public final void onPause() {
        String str = AbstractC0546Fg.a;
        if (AbstractC2894ag3.b(AbstractC0546Fg.d, m())) {
            AbstractC0546Fg.d = null;
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        String str = AbstractC0546Fg.a;
        AbstractC0546Fg.d = m();
    }

    @Override // android.app.Activity
    public final void onStop() {
        if (!this.k0) {
            String str = AbstractC0546Fg.a;
            AbstractC0546Fg.b = null;
            AbstractC0546Fg.d = null;
        }
        super.onStop();
    }
}
