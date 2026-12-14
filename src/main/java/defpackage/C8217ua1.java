package defpackage;

import android.content.Context;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: ua1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8217ua1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C3937eb1 P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ C4084f8 R;
    public final /* synthetic */ InterfaceC0139Bi0 S;
    public final /* synthetic */ C3816e8 T;
    public final /* synthetic */ C5412k6 U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ C1563Pa1 W;
    public final /* synthetic */ InterfaceC0139Bi0 X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ List a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8217ua1(C3937eb1 c3937eb1, int i, C4084f8 c4084f8, C3816e8 c3816e8, C5412k6 c5412k6, boolean z, C1563Pa1 c1563Pa1, C2862aa1 c2862aa1, String str, String str2, List list) {
        super(2);
        C6724p01 c6724p01 = C6724p01.p0;
        this.P = c3937eb1;
        this.Q = i;
        this.R = c4084f8;
        this.S = c6724p01;
        this.T = c3816e8;
        this.U = c5412k6;
        this.V = z;
        this.W = c1563Pa1;
        this.X = c2862aa1;
        this.Y = str;
        this.Z = str2;
        this.a0 = list;
    }

    public static final C7230qt0 c(String str, C5412k6 c5412k6, C3937eb1 c3937eb1, String str2, List list, WU wu, InterfaceC0139Bi0 interfaceC0139Bi0, C2862aa1 c2862aa1, boolean z) {
        String str3 = c5412k6.i;
        String str4 = c3937eb1.h0;
        if (str4 == null) {
            str4 = str2;
        }
        String str5 = (String) AbstractC6552oM.K(list);
        if (str5 == null) {
            str5 = "";
        }
        C9069xk0 c9069xk0 = new C9069xk0(str, str3, str4, str5);
        if (z) {
            String str6 = c9069xk0.g;
            String str7 = c9069xk0.h;
            if (str7.length() == 0) {
                str7 = "auto";
            }
            StringBuilder sb = new StringBuilder("model=");
            AbstractC0707Gu0.p(sb, c9069xk0.b, " voice=", str6, " lang=");
            sb.append((Object) str7);
            String string = sb.toString();
            String str8 = c3937eb1.h0;
            if (str8 != null) {
                str2 = str8;
            }
            AbstractC7896tN0.l("VOICE gemini-tts ", string, " persona_voice=", str2);
        }
        return new C7230qt0(wu, c9069xk0, interfaceC0139Bi0, new NV0(z, c2862aa1, 1), null, 224);
    }

    public static final C2323Wi1 e(WU wu, C3937eb1 c3937eb1, String str, C1563Pa1 c1563Pa1, InterfaceC0139Bi0 interfaceC0139Bi0, String str2) {
        String str3 = c3937eb1.h0;
        return new C2323Wi1(wu, str3 == null ? str : str3, c1563Pa1, new S8(24, str2, c1563Pa1), interfaceC0139Bi0);
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C5495kP2 c5495kP2;
        N40 n40;
        FG2 fg2;
        int i = 5;
        int i2 = 4;
        WU wu = (WU) obj;
        InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) obj2;
        C3937eb1 c3937eb1 = this.P;
        String str = c3937eb1.S ? "" : "live";
        int i3 = this.Q;
        int iC = AbstractC0094Ax.C(i3);
        InterfaceC0139Bi0 interfaceC0139Bi1 = this.X;
        if (iC == 0) {
            return new C5495kP2("live", e(wu, this.P, this.Y, this.W, interfaceC0139Bi0, this.Z), c(this.Z, this.U, this.P, this.Y, this.a0, wu, interfaceC0139Bi0, (C2862aa1) interfaceC0139Bi1, false), "gemini_tts", null, false, false, false, false, 496);
        }
        C4084f8 c4084f8 = this.R;
        C3816e8 c3816e8 = this.T;
        if (iC == 1) {
            c5495kP2 = new C5495kP2(AbstractC6494o8.a(i3), new C7230qt0(wu, new C2162Uu0(c4084f8.e), interfaceC0139Bi0, new C7949ta1(i3, (C2862aa1) interfaceC0139Bi1, 0), null, 224), c3937eb1.S ? null : e(wu, c3937eb1, this.Y, this.W, interfaceC0139Bi0, this.Z), str, c3816e8.b("hunterScript"), true, true, false, false, 384);
        } else {
            if (iC == 2) {
                C4545gr1 c4545gr1 = C4545gr1.a;
                C7949ta1 c7949ta1 = new C7949ta1(i3, (C2862aa1) interfaceC0139Bi1, 1);
                Context applicationContext = c3937eb1.a.getApplicationContext();
                C7345rJ1 c7345rJ1 = C7345rJ1.a;
                return new C5495kP2(AbstractC6494o8.a(i3), new C7762ss1(wu, new DV0(applicationContext, 21), interfaceC0139Bi0, c7949ta1, new C6762p8(applicationContext, i2), new C6742p4(applicationContext, 13), new C6742p4(applicationContext, 14), new C6762p8(applicationContext, i), new DV0(applicationContext, 22)), c3937eb1.S ? null : e(wu, c3937eb1, this.Y, this.W, interfaceC0139Bi0, this.Z), str, c3816e8.b("hunterScript"), true, true, false, false, 384);
            }
            if (iC == 3) {
                return new C5495kP2(AbstractC6494o8.a(i3), c(this.Z, this.U, this.P, this.Y, this.a0, wu, interfaceC0139Bi0, (C2862aa1) interfaceC0139Bi1, true), e(wu, this.P, this.Y, this.W, interfaceC0139Bi0, this.Z), "live", null, false, false, false, false, 496);
            }
            C5412k6 c5412k6 = this.U;
            if (iC == 4) {
                return new C5495kP2(AbstractC6494o8.a(i3), new C7230qt0(wu, new C2679Zt1(c4084f8.b, c5412k6.b, c5412k6.j, this.V ? "nova" : "onyx", this.W), interfaceC0139Bi0, new C7949ta1(i3, (C2862aa1) interfaceC0139Bi1, 2), null, 224), c3937eb1.S ? null : e(wu, c3937eb1, this.Y, this.W, interfaceC0139Bi0, this.Z), str, null, false, false, false, false, 496);
            }
            if (iC != 5) {
                throw new C6288nN();
            }
            Map map = O40.a;
            QH0 qh0 = c3937eb1.M;
            String str2 = qh0.a;
            boolean zA = AbstractC6822pM1.a("actingMode");
            boolean z = c3816e8.g;
            if (z || zA) {
                boolean zContains = PH0.a.contains(str2);
                boolean z2 = c3937eb1.j != FC0.O;
                StringBuilder sb = new StringBuilder();
                sb.append(z ? c3816e8.b("elevenTags") : (String) PU0.d("elevenTags", O40.a));
                if (zContains) {
                    sb.append("\n\n");
                    sb.append(z ? c3816e8.b("elevenDevanagari") : (String) PU0.d("elevenDevanagari", O40.a));
                }
                sb.append("\n\n");
                String str3 = z2 ? "elevenReel" : "elevenReelFriend";
                sb.append(z ? c3816e8.b(str3) : (String) PU0.d(str3, O40.a));
                n40 = new N40(sb.toString(), z ? "pack" : "insider_local", z2 ? "romantic" : "friend", zContains);
            } else {
                n40 = null;
            }
            InterfaceC0139Bi0 interfaceC0139Bi2 = this.S;
            if (n40 == null && c3937eb1.S) {
                interfaceC0139Bi2.k("VOICE ultra: no notes in the rule pack, open register - not spoken");
                return new C5495kP2(AbstractC6494o8.a(i3), new C7592sE0(), null, null, null, false, false, false, false, 508);
            }
            if (n40 == null) {
                interfaceC0139Bi2.k("VOICE ultra: no notes in the rule pack - the live voice reads");
                return new C5495kP2("live", e(wu, this.P, this.Y, this.W, interfaceC0139Bi0, this.Z), c(this.Z, this.U, this.P, this.Y, this.a0, wu, interfaceC0139Bi0, (C2862aa1) interfaceC0139Bi1, false), "gemini_tts", null, false, false, false, false, 496);
            }
            C8933xE1 c8933xE1 = C8933xE1.a;
            String strF = C8933xE1.f();
            String str4 = c5412k6.k;
            FG2[] fg2ArrValues = FG2.values();
            int length = fg2ArrValues.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    fg2 = null;
                    break;
                }
                fg2 = fg2ArrValues[i4];
                if (AbstractC2894ag3.b(fg2.O, str4)) {
                    break;
                }
                i4++;
            }
            FG2 fg3 = fg2 == null ? FG2.CUTE : fg2;
            Set set = P40.a;
            EG2 eg2 = new EG2(strF, fg3, P40.a(qh0.a, qh0.c), new Z91(c3937eb1, 18), this.S);
            String str5 = eg2.c.O;
            String str6 = eg2.d;
            if (str6.length() == 0) {
                str6 = "auto";
            }
            String str7 = "voice=" + str5 + " lang=" + ((Object) str6);
            String str8 = n40.b ? "devanagari" : "own";
            StringBuilder sbB = AbstractC2868ab2.b("VOICE ultra ", str7, " notes=");
            sbB.append(n40.c);
            sbB.append(" reel=");
            sbB.append(n40.d);
            sbB.append(" script=");
            sbB.append(str8);
            interfaceC0139Bi2.k(sbB.toString());
            c5495kP2 = new C5495kP2(AbstractC6494o8.a(i3), new C7230qt0(wu, eg2, interfaceC0139Bi0, new C7949ta1(i3, (C2862aa1) interfaceC0139Bi1, 3), new C2862aa1(c3937eb1, 12), 96), c3937eb1.S ? null : e(wu, c3937eb1, this.Y, this.W, interfaceC0139Bi0, this.Z), str, n40.a, true, false, true, n40.b, 64);
        }
        return c5495kP2;
    }
}
