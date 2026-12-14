package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: loaded from: classes.dex */
public final class WR extends HH0 implements InterfaceC0139Bi0 {
    public static final WR Q = new WR(1, 0);
    public static final WR R = new WR(1, 1);
    public static final WR S = new WR(1, 2);
    public static final WR T = new WR(1, 3);
    public static final WR U = new WR(1, 4);
    public static final WR V = new WR(1, 5);
    public static final WR W = new WR(1, 6);
    public static final WR X = new WR(1, 7);
    public static final WR Y = new WR(1, 8);
    public static final WR Z = new WR(1, 9);
    public static final WR a0 = new WR(1, 10);
    public static final WR b0 = new WR(1, 11);
    public static final WR c0 = new WR(1, 12);
    public static final WR d0 = new WR(1, 13);
    public static final WR e0 = new WR(1, 14);
    public static final WR f0 = new WR(1, 15);
    public static final WR g0 = new WR(1, 16);
    public static final WR h0 = new WR(1, 17);
    public static final WR i0 = new WR(1, 18);
    public static final WR j0 = new WR(1, 19);
    public static final WR k0 = new WR(1, 20);
    public static final WR l0 = new WR(1, 21);
    public static final WR m0 = new WR(1, 22);
    public static final WR n0 = new WR(1, 23);
    public static final WR o0 = new WR(1, 24);
    public static final WR p0 = new WR(1, 25);
    public static final WR q0 = new WR(1, 26);
    public static final WR r0 = new WR(1, 27);
    public static final WR s0 = new WR(1, 28);
    public static final WR t0 = new WR(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ WR(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        boolean z = false;
        UG2 ug2 = UG2.a;
        switch (this.P) {
            case 0:
                return Long.valueOf(((UR) obj).e);
            case 1:
                return Long.valueOf(((UR) obj).a);
            case 2:
                return ((FS) obj).a;
            case 3:
                return ((FS) obj).a;
            case 4:
                return Long.valueOf(((XS) obj).o);
            case 5:
                return Long.valueOf(((XS) obj).a);
            case 6:
                return ((XS) obj).b();
            case 7:
                return AbstractC5868ln2.p0(60, (String) obj);
            case 8:
                C5780lU c5780lU = (C5780lU) obj;
                return (c5780lU.a ? "User: " : "Maya: ").concat(AbstractC5868ln2.s0(c5780lU.b).toString().replace('\n', ' '));
            case 9:
                return AbstractC6079mb1.e("\"", (String) obj, "\"");
            case 10:
                return ug2;
            case 11:
                return obj;
            case 12:
                float[] fArr = ((C7672sY0) obj).a;
                return ug2;
            case TYPE_UINT32_VALUE:
                float[] fArr2 = ((C7672sY0) obj).a;
                return ug2;
            case TYPE_ENUM_VALUE:
                C6869pY0 c6869pY0 = (C6869pY0) obj;
                Integer numValueOf = Integer.valueOf(c6869pY0.b().O);
                LQ1 lq1 = SW.a;
                return new C5911ly1(numValueOf, SW.a((String) ((C6333nY0) c6869pY0.a()).get(1)));
            case TYPE_SFIXED32_VALUE:
                return Boolean.valueOf(((MayaAccessibilityService) obj).performGlobalAction(2));
            case 16:
                return Boolean.valueOf(((MayaAccessibilityService) obj).performGlobalAction(1));
            case TYPE_SINT32_VALUE:
                return Boolean.valueOf(((MayaAccessibilityService) obj).performGlobalAction(3));
            case TYPE_SINT64_VALUE:
                AbstractC3806e6.c((String) obj);
                return ug2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C2493Xz c2493Xz = ((MZ1) obj).a;
                String strC = c2493Xz.c();
                C9632zr c9632zr = c2493Xz.e;
                return AbstractC3708dj.l(AbstractC1329Mu.l("\"", c9632zr.d(), strC, "\" at (", ", "), c9632zr.e(), ")");
            case 20:
                return AbstractC6079mb1.e("\"", (String) obj, "\"");
            case 21:
                return Boolean.valueOf(AbstractC8333v03.b(obj));
            case 22:
                C6869pY0 c6869pY1 = (C6869pY0) obj;
                return c6869pY1.a().get(1) + " " + c6869pY1.a().get(2) + " XXXX" + c6869pY1.a().get(4);
            case 23:
                return "XXXX XXXX XXXX " + ((C6869pY0) obj).a().get(1);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return "XXXX XXXX " + ((C6869pY0) obj).a().get(3);
            case 25:
                C6869pY0 c6869pY2 = (C6869pY0) obj;
                return "XXXXX" + AbstractC5868ln2.U(AbstractC5868ln2.q0(2, (String) c6869pY2.a().get(2)), 4, 'X') + c6869pY2.a().get(3);
            case 26:
                String str = (String) obj;
                if (AbstractC8011tn2.u(str, "ppt/slides/slide", false) && AbstractC8011tn2.l(str, ".xml", false)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 27:
                String str2 = (String) obj;
                return Boolean.valueOf(str2.equals("xl/sharedStrings.xml") || AbstractC8011tn2.u(str2, "xl/worksheets/", false));
            case 28:
                String strX = AbstractC5868ln2.X("# ", AbstractC5868ln2.X("## ", AbstractC5868ln2.X("- ", (String) obj)));
                if (strX.length() > 80) {
                    strX = AbstractC3708dj.j(AbstractC5868ln2.u0(AbstractC5868ln2.p0(77, strX)).toString(), "...");
                }
                return AbstractC6079mb1.e("'", strX, "'");
            default:
                return AbstractC5868ln2.s0((String) obj).toString();
        }
    }
}
