package com.getmaya.android.tapsend;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.nfc.NfcAdapter;
import android.os.Build;
import android.os.Bundle;
import defpackage.AN;
import defpackage.AbstractActivityC9503zN;
import defpackage.AbstractC3672db3;
import defpackage.AbstractC5030if3;
import defpackage.AbstractC6168mv2;
import defpackage.AbstractC6552oM;
import defpackage.AbstractC6820pM;
import defpackage.AbstractC7088qM;
import defpackage.AbstractC8790wh3;
import defpackage.AbstractC9172y73;
import defpackage.B52;
import defpackage.BG2;
import defpackage.C0085Au2;
import defpackage.C0189Bu2;
import defpackage.C0397Du2;
import defpackage.C0605Fu2;
import defpackage.C0609Fv2;
import defpackage.C0713Gv2;
import defpackage.C1228Lu2;
import defpackage.C1852Ru2;
import defpackage.C2060Tu2;
import defpackage.C2544Yl2;
import defpackage.C3208br2;
import defpackage.C4562gv2;
import defpackage.C4830hv2;
import defpackage.C8019tp2;
import defpackage.C9126xy1;
import defpackage.EnumC3746ds2;
import defpackage.H53;
import defpackage.I2;
import defpackage.JN;
import defpackage.N2;
import defpackage.Q50;
import defpackage.RunnableC1963Sw1;
import defpackage.T03;
import defpackage.U63;
import defpackage.YB0;
import defpackage.ZB0;
import defpackage.ZN1;
import java.io.File;
import java.lang.ref.WeakReference;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, d2 = {"Lcom/getmaya/android/tapsend/TapSendActivity;", "LzN;", "<init>", "()V", "d83", "Lmv2;", "state", "app_release"}, k = 1, mv = {1, 9, 0})
public final class TapSendActivity extends AbstractActivityC9503zN {
    public static final Set n0 = B52.i(EnumC3746ds2.Q, EnumC3746ds2.R, EnumC3746ds2.T);
    public static final C2544Yl2 o0;
    public static final ZN1 p0;
    public static final C2544Yl2 q0;
    public static final ZN1 r0;
    public static final AtomicLong s0;
    public static final Object t0;
    public static final HashSet u0;
    public static final HashSet v0;
    public final C3208br2 i0 = new C3208br2(new C0085Au2(this, 0));
    public final C9126xy1 j0;
    public final C9126xy1 k0;
    public boolean l0;
    public final N2 m0;

    static {
        C2544Yl2 c2544Yl2A = U63.a(Boolean.FALSE);
        o0 = c2544Yl2A;
        p0 = new ZN1(c2544Yl2A);
        C2544Yl2 c2544Yl2A2 = U63.a(0L);
        q0 = c2544Yl2A2;
        r0 = new ZN1(c2544Yl2A2);
        s0 = new AtomicLong(System.nanoTime() & 4294967295L);
        t0 = new Object();
        u0 = new HashSet();
        v0 = new HashSet();
    }

    public TapSendActivity() {
        Q50 q50 = Q50.O;
        H53 h53 = H53.Y;
        this.j0 = T03.h(q50, h53);
        this.k0 = T03.h(q50, h53);
        this.m0 = k(new C8019tp2(this, 5), new I2(6));
    }

    public static ArrayList p(Intent intent) {
        if (Build.VERSION.SDK_INT >= 33) {
            if (intent != null) {
                return intent.getParcelableArrayListExtra("tapsend_files", Uri.class);
            }
            return null;
        }
        if (intent != null) {
            return intent.getParcelableArrayListExtra("tapsend_files");
        }
        return null;
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(BG2.i(context));
    }

    public final C1852Ru2 l() {
        return (C1852Ru2) this.i0.getValue();
    }

    public final void m() {
        List list = (List) this.j0.getValue();
        if (list.isEmpty()) {
            return;
        }
        AbstractC5030if3.f(AbstractC8790wh3.a(this), null, 0, new C0397Du2(null, getApplicationContext(), this, list), 3);
    }

    public final void n(Intent intent) {
        ArrayList arrayListP = p(intent);
        if (arrayListP == null || arrayListP.isEmpty()) {
            return;
        }
        this.j0.setValue(arrayListP);
        List stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("tapsend_mimes") : null;
        if (stringArrayListExtra == null) {
            stringArrayListExtra = Q50.O;
        }
        ZB0 zb0E = AbstractC6820pM.e(arrayListP);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0E, 10));
        YB0 it = zb0E.iterator();
        while (it.Q) {
            String str = (String) AbstractC6552oM.L(it.a(), stringArrayListExtra);
            if (str == null || str.length() == 0) {
                str = null;
            }
            arrayList.add(str);
        }
        this.k0.setValue(arrayList);
    }

    public final void o(Intent intent) {
        boolean z;
        List listP = p(intent);
        if (listP == null) {
            listP = Q50.O;
        }
        if (listP.isEmpty()) {
            return;
        }
        long longExtra = intent != null ? intent.getLongExtra("tapsend_request", 0L) : 0L;
        boolean z2 = false;
        if (intent != null && intent.getBooleanExtra("tapsend_from_voice", false)) {
            synchronized (t0) {
                if (longExtra == 0) {
                    z = false;
                } else if (u0.contains(Long.valueOf(longExtra))) {
                    z = false;
                } else {
                    v0.add(Long.valueOf(longExtra));
                    z = true;
                }
            }
            if (z) {
                z2 = true;
            }
        }
        if (((AbstractC6168mv2) l().c.O.getValue()).a()) {
            AbstractC9172y73.d("screen start_ignored busy");
        } else {
            l().g();
            l().a(listP, z2, z2);
        }
        if (longExtra != 0) {
            C2544Yl2 c2544Yl2 = q0;
            Long lValueOf = Long.valueOf(longExtra);
            c2544Yl2.getClass();
            c2544Yl2.j(null, lValueOf);
        }
    }

    @Override // defpackage.AbstractActivityC9503zN, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n(getIntent());
        if (bundle == null) {
            o(getIntent());
        }
        try {
            AbstractC3672db3.c(this, null);
        } catch (Throwable unused) {
        }
        AN.a(this, new JN(new C0189Bu2(this, 1), true, 489953935));
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        File parentFile;
        if (isFinishing()) {
            Context applicationContext = getApplicationContext();
            Iterator it = ((List) this.j0.getValue()).iterator();
            do {
                if (!it.hasNext()) {
                    parentFile = null;
                    break;
                } else {
                    Uri uri = (Uri) it.next();
                    SecureRandom secureRandom = C0713Gv2.a;
                    parentFile = C0713Gv2.a(applicationContext, uri) ? new File(uri.getPath()).getParentFile() : null;
                }
            } while (parentFile == null);
            AbstractC6168mv2 abstractC6168mv2 = (AbstractC6168mv2) l().c.O.getValue();
            if (abstractC6168mv2.a()) {
                SecureRandom secureRandom2 = C0713Gv2.a;
                if (parentFile != null) {
                    AbstractC5030if3.f(C0713Gv2.b, null, 0, new C0609Fv2(C1852Ru2.i.r(applicationContext), parentFile, null), 3);
                }
            } else {
                if (!abstractC6168mv2.c() && !(abstractC6168mv2 instanceof C4830hv2)) {
                    C1852Ru2 c1852Ru2L = l();
                    C1228Lu2 c1228Lu2 = c1852Ru2L.f;
                    c1852Ru2L.d(C2060Tu2.b);
                    if (c1228Lu2 != null) {
                        C1852Ru2.j(c1228Lu2);
                    }
                }
                l().g();
                if (!this.l0 && parentFile != null) {
                    Thread thread = new Thread(new RunnableC1963Sw1(parentFile, 15));
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
        super.onDestroy();
    }

    @Override // defpackage.AbstractActivityC9503zN, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        ArrayList arrayListP = p(intent);
        if (!(arrayListP == null || arrayListP.isEmpty())) {
            setIntent(intent);
            n(intent);
            o(intent);
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        C1852Ru2 c1852Ru2L = l();
        WeakReference weakReference = c1852Ru2L.g;
        if ((weakReference != null ? (Activity) weakReference.get() : null) == this) {
            c1852Ru2L.g = null;
        }
        try {
            NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(this);
            if (defaultAdapter != null) {
                defaultAdapter.disableReaderMode(this);
            }
        } catch (Throwable unused) {
        }
        C2544Yl2 c2544Yl2 = o0;
        Boolean bool = Boolean.FALSE;
        c2544Yl2.getClass();
        c2544Yl2.j(null, bool);
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        C2544Yl2 c2544Yl2 = o0;
        Boolean bool = Boolean.TRUE;
        c2544Yl2.getClass();
        c2544Yl2.j(null, bool);
        C1852Ru2 c1852Ru2L = l();
        c1852Ru2L.getClass();
        c1852Ru2L.g = new WeakReference(this);
        c1852Ru2L.e(this);
        Object value = l().c.O.getValue();
        C4562gv2 c4562gv2 = value instanceof C4562gv2 ? (C4562gv2) value : null;
        if (c4562gv2 == null) {
            return;
        }
        if (n0.contains(c4562gv2.a.a())) {
            AbstractC5030if3.f(AbstractC8790wh3.a(this), null, 0, new C0605Fu2(this, c4562gv2, null), 3);
        }
    }
}
