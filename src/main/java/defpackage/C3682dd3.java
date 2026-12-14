package defpackage;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: renamed from: dd3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3682dd3 {
    public static Ah3 j;
    public static final C6741p33 k;
    public final String a;
    public final String b;
    public final Tc3 c;
    public final C3933ea2 d;
    public final C8795wi3 e;
    public final C8795wi3 f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new C6741p33(objArr, 1);
    }

    public C3682dd3(Context context, C3933ea2 c3933ea2, Xc3 xc3) {
        new HashMap();
        this.a = context.getPackageName();
        this.b = AbstractC3343cN.a(context);
        this.d = c3933ea2;
        this.c = xc3;
        C8770wd3.h0();
        this.g = "vision-common";
        LW1 lw1C = LW1.C();
        CallableC7481rp0 callableC7481rp0 = new CallableC7481rp0(this, 1);
        lw1C.getClass();
        this.e = LW1.K(callableC7481rp0);
        LW1 lw1C2 = LW1.C();
        c3933ea2.getClass();
        CallableC2879ad3 callableC2879ad3 = new CallableC2879ad3(c3933ea2, 0);
        lw1C2.getClass();
        this.f = LW1.K(callableC2879ad3);
        C6741p33 c6741p33 = k;
        this.h = c6741p33.containsKey("vision-common") ? C4869i40.d(context, (String) c6741p33.get("vision-common"), false) : -1;
    }
}
