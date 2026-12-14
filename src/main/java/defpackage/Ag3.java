package defpackage;

import android.content.Context;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class Ag3 {
    public static final C6458o03 b = C6458o03.a(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public Ag3(Context context, C3933ea2 c3933ea2) {
        new HashMap();
        new HashMap();
        context.getPackageName();
        AbstractC3343cN.a(context);
        synchronized (Rg3.class) {
            if (Rg3.P == null) {
                Rg3.P = new Rg3(0);
            }
        }
        this.a = "common";
        LW1 lw1C = LW1.C();
        CallableC7481rp0 callableC7481rp0 = new CallableC7481rp0(this, 2);
        lw1C.getClass();
        LW1.K(callableC7481rp0);
        LW1 lw1C2 = LW1.C();
        Objects.requireNonNull(c3933ea2);
        CallableC2879ad3 callableC2879ad3 = new CallableC2879ad3(c3933ea2, 1);
        lw1C2.getClass();
        LW1.K(callableC2879ad3);
        C6458o03 c6458o03 = b;
        if (c6458o03.containsKey("common")) {
            C4869i40.d(context, (String) c6458o03.get("common"), false);
        }
    }
}
