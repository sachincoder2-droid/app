package defpackage;

import android.content.Context;
import java.io.IOException;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* JADX INFO: renamed from: ld3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5823ld3 implements Tc3 {
    public final C3061bJ0 a;
    public final C3061bJ0 b;
    public final Qc3 c;

    public C5823ld3(Context context, Qc3 qc3) {
        this.c = qc3;
        C1953Su c1953Su = C1953Su.e;
        ZE2.b(context);
        XE2 xe2C = ZE2.a().c(c1953Su);
        if (C1953Su.d.contains(new B60("json"))) {
            this.a = new C3061bJ0(new C4753hd3(xe2C, 0));
        }
        this.b = new C3061bJ0(new C4753hd3(xe2C, 1));
    }

    public static C0982Jl b(Qc3 qc3, AW2 aw2) {
        byte[] bArrB;
        int i = qc3.c;
        ((Fb3) aw2.Q).h = Boolean.valueOf(1 == (i ^ 1));
        Fb3 fb3 = (Fb3) aw2.Q;
        fb3.f = Boolean.FALSE;
        Ob3 ob3 = new Ob3(fb3);
        C2231Vl1 c2231Vl1 = (C2231Vl1) aw2.P;
        c2231Vl1.P = ob3;
        try {
            C8770wd3.h0();
            H53 h53 = H53.f0;
            if (i == 0) {
                C5431k93 c5431k93 = new C5431k93(c2231Vl1);
                AE0 ae0 = new AE0();
                h53.g(ae0);
                ae0.R = true;
                StringWriter stringWriter = new StringWriter();
                try {
                    NE0 ne0 = new NE0(stringWriter, ae0.O, ae0.P, ae0.Q, ae0.R);
                    ne0.f(c5431k93);
                    ne0.h();
                    ne0.b.flush();
                } catch (IOException unused) {
                }
                bArrB = stringWriter.toString().getBytes("utf-8");
            } else {
                C5431k93 c5431k94 = new C5431k93(c2231Vl1);
                C2231Vl1 c2231Vl2 = new C2231Vl1(18);
                h53.g(c2231Vl2);
                bArrB = new DM1(new HashMap((HashMap) c2231Vl2.P), new HashMap((HashMap) c2231Vl2.Q), (TZ2) c2231Vl2.R).b(c5431k94);
            }
            return new C0982Jl(bArrB, EnumC3337cL1.P, null);
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }

    @Override // defpackage.Tc3
    public final void a(AW2 aw2) {
        Qc3 qc3 = this.c;
        if (qc3.c != 0) {
            ((YE2) this.b.get()).a(b(qc3, aw2));
            return;
        }
        C3061bJ0 c3061bJ0 = this.a;
        if (c3061bJ0 != null) {
            ((YE2) c3061bJ0.get()).a(b(qc3, aw2));
        }
    }
}
