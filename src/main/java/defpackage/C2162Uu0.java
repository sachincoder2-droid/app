package defpackage;

import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: Uu0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2162Uu0 implements InterfaceC6031mP2 {
    public static volatile long g;
    public static final C0432Ed1 h;
    public static final C3208br2 i;
    public final String a;
    public final C4273fq1 b;
    public final String c;
    public final InterfaceC0035Ai0 d;
    public final String e;
    public String f;

    static {
        Pattern pattern = C0432Ed1.d;
        h = AbstractC2983b13.b("application/json; charset=utf-8");
        i = new C3208br2(C0683Go0.e0);
    }

    public C2162Uu0(String str) {
        C4273fq1 c4273fq1 = (C4273fq1) i.getValue();
        C2058Tu0 c2058Tu0 = C2058Tu0.W;
        this.a = str;
        this.b = c4273fq1;
        this.c = "https://api.getmaya.cloud/tts/v1";
        this.d = c2058Tu0;
        this.e = "hunter";
        this.f = "";
    }

    @Override // defpackage.InterfaceC6031mP2
    public final void a() {
        long jLongValue = ((Number) this.d.a()).longValue();
        if (jLongValue - g < 600000) {
            return;
        }
        g = jLongValue;
        d("[neutral] हाँ।", C0283Cs0.V, C0283Cs0.W);
    }

    @Override // defpackage.InterfaceC6031mP2
    public final C7095qN2 b(String str, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1) {
        S72.g.getClass();
        if (!C3809e62.f(this.a)) {
            return new C7095qN2(600000L, 1, "the key is empty or has whitespace in it");
        }
        LQ1 lq1 = AbstractC1226Lu0.a;
        String strP0 = AbstractC5868ln2.p0(1200, AbstractC1226Lu0.a(str, this.f));
        C7095qN2 c7095qN2D = d(strP0, interfaceC0139Bi0, interfaceC0139Bi1);
        if (c7095qN2D == null) {
            C6869pY0 c6869pY0 = (C6869pY0) Z42.j(LQ1.c(AbstractC1226Lu0.a, strP0));
            String strGroup = c6869pY0 != null ? c6869pY0.a.group() : null;
            if (strGroup != null) {
                this.f = strGroup;
            }
        }
        return c7095qN2D;
    }

    @Override // defpackage.InterfaceC6031mP2
    public final int c() {
        return 0;
    }

    public final C7095qN2 d(String str, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1) {
        String string = AbstractC0094Ax.A("text", str, "mood", "neutral").put("format", "pcm").toString();
        KT1 kt1 = new KT1();
        kt1.f(this.c + "/speak");
        StringBuilder sb = new StringBuilder("Bearer ");
        sb.append(this.a);
        kt1.c.g("Authorization", sb.toString());
        Charset charset = SD.a;
        C0432Ed1 c0432Ed1D = h;
        if (c0432Ed1D != null) {
            Charset charsetA = c0432Ed1D.a(null);
            if (charsetA == null) {
                Pattern pattern = C0432Ed1.d;
                c0432Ed1D = AbstractC6494o8.d(c0432Ed1D, "; charset=utf-8");
            } else {
                charset = charsetA;
            }
        }
        byte[] bytes = string.getBytes(charset);
        int length = bytes.length;
        AbstractC5471kJ2.c(bytes.length, 0, length);
        kt1.d("POST", new NT1(c0432Ed1D, length, bytes, 0));
        C4420gO1 c4420gO1B = this.b.b(kt1.a());
        interfaceC0139Bi0.k(c4420gO1B);
        GU1 gu1F = c4420gO1B.f();
        try {
            int i2 = gu1F.R;
            C6026mO1 c6026mO1 = gu1F.U;
            if (i2 != 200) {
                LQ1 lq1 = AbstractC1226Lu0.a;
                String strY = c6026mO1 != null ? c6026mO1.y() : null;
                if (strY == null) {
                    strY = "";
                }
                C7095qN2 c7095qN2D = AbstractC1226Lu0.d(((Number) this.d.a()).longValue(), i2, strY);
                AbstractC8254uh3.a(gu1F, null);
                return c7095qN2D;
            }
            if (c6026mO1 == null) {
                C7095qN2 c7095qN2 = new C7095qN2(6, "no body");
                AbstractC8254uh3.a(gu1F, null);
                return c7095qN2;
            }
            InputStream inputStreamC = c6026mO1.c();
            C4368gB1 c4368gB1 = new C4368gB1(interfaceC0139Bi1);
            byte[] bArr = new byte[8192];
            while (true) {
                int i3 = inputStreamC.read(bArr);
                if (i3 < 0) {
                    c4368gB1.e();
                    AbstractC8254uh3.a(gu1F, null);
                    return null;
                }
                c4368gB1.d(i3, bArr);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8254uh3.a(gu1F, th);
                throw th2;
            }
        }
    }

    @Override // defpackage.InterfaceC6031mP2
    public final String getName() {
        return this.e;
    }
}
