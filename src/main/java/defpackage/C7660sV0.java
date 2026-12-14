package defpackage;

import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: sV0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7660sV0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Object S;
    public Object T;
    public String U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ String X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ C8732wV0 Z;
    public final /* synthetic */ C2487Xx1 a0;
    public final /* synthetic */ C8454vS2 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7660sV0(String str, String str2, C8732wV0 c8732wV0, C2487Xx1 c2487Xx1, C8454vS2 c8454vS2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.X = str;
        this.Y = str2;
        this.Z = c8732wV0;
        this.a0 = c2487Xx1;
        this.b0 = c8454vS2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7660sV0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7660sV0 c7660sV0 = new C7660sV0(this.X, this.Y, this.Z, this.a0, this.b0, interfaceC4174fU);
        c7660sV0.W = obj;
        return c7660sV0;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00da  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e9 A[LOOP:0: B:28:0x00e1->B:30:0x00e9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:37:0x0108  */
    /* JADX WARN: Code duplicated, block: B:52:0x0135  */
    /* JADX WARN: Code duplicated, block: B:54:0x0148  */
    /* JADX WARN: Code duplicated, block: B:56:0x0167  */
    /* JADX WARN: Code duplicated, block: B:59:0x0188 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x0189  */
    /* JADX WARN: Code duplicated, block: B:63:0x019c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x019d  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ec A[EDGE_INSN: B:67:0x00ec->B:31:0x00ec BREAK  A[LOOP:0: B:28:0x00e1->B:30:0x00e9], SYNTHETIC] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        VX vxC;
        VX vxC2;
        Object objA;
        Object objH;
        String str;
        C5790lW1 c5790lW1;
        VX vx;
        AbstractC7382rS2 abstractC7382rS2;
        VX vx2;
        C1876Sa2 c1876Sa2;
        C1876Sa2 c1876Sa3;
        Object objW;
        VX vx3;
        C5790lW1 c5790lW2;
        C6847pS2 c6847pS2;
        String str2;
        int i;
        int i2;
        int I;
        String lowerCase;
        boolean z;
        String str3;
        List list;
        Object objW2;
        C5790lW1 c5790lW3;
        XU xu = XU.O;
        int i3 = this.V;
        String str4 = this.X;
        if (i3 != 0) {
            if (i3 == 1) {
                vxC2 = (VX) this.S;
                VX vx4 = (VX) this.W;
                Gg3.i(obj);
                vxC = vx4;
                objA = obj;
            } else if (i3 == 2) {
                String str5 = this.U;
                c5790lW1 = (C5790lW1) this.T;
                VX vx5 = (VX) this.S;
                VX vx6 = (VX) this.W;
                Gg3.i(obj);
                str = str5;
                vxC2 = vx5;
                vx = vx6;
                objH = obj;
                abstractC7382rS2 = (AbstractC7382rS2) objH;
                if (abstractC7382rS2 instanceof C6847pS2) {
                    c6847pS2 = (C6847pS2) abstractC7382rS2;
                    str2 = c6847pS2.a;
                    i = 0;
                    i2 = 0;
                    while (true) {
                        I = AbstractC5868ln2.I(i2, str2, "<loc", true);
                        if (I >= 0) {
                            break;
                        }
                        i++;
                        i2 = I + 4;
                    }
                    if (i == 0) {
                        lowerCase = c6847pS2.c.toLowerCase(Locale.ROOT);
                        if (str2.length() > 0 || str2.charAt(0) != 31) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (!AbstractC5868ln2.x(lowerCase, "gzip", false) || AbstractC5868ln2.x(lowerCase, "zip", false) || z) {
                            str3 = "gzip file hai, XML nahi";
                        } else if (AbstractC5868ln2.x(str2, "<html", true)) {
                            str3 = "HTML page mila, sitemap nahi";
                        } else {
                            str3 = AbstractC8011tn2.o(str2) ? "file khaali thi" : "isme koi <loc> URL nahi mila";
                        }
                        c1876Sa2 = new C1876Sa2(0, 44, str, str3, false, false, false);
                        vx2 = vx;
                    } else {
                        vx2 = vx;
                        c1876Sa2 = new C1876Sa2(i, 16, str, null, true, AbstractC5868ln2.x(str2, "<sitemapindex", true), c6847pS2.b);
                    }
                } else {
                    vx2 = vx;
                    c1876Sa2 = new C1876Sa2(0, 62, null, null, false, false, false);
                }
                c1876Sa3 = c1876Sa2;
                this.W = vxC2;
                this.S = c5790lW1;
                this.T = c1876Sa3;
                this.U = null;
                this.V = 3;
                objW = vx2.W(this);
                if (objW == xu) {
                    return xu;
                }
                vx3 = vxC2;
                c5790lW2 = c5790lW1;
                list = (List) objW;
                this.W = c5790lW2;
                this.S = c1876Sa3;
                this.T = list;
                this.V = 4;
                objW2 = vx3.W(this);
                if (objW2 == xu) {
                    return xu;
                }
                c5790lW3 = c5790lW2;
            } else if (i3 == 3) {
                c1876Sa3 = (C1876Sa2) this.T;
                c5790lW2 = (C5790lW1) this.S;
                vx3 = (VX) this.W;
                Gg3.i(obj);
                objW = obj;
                list = (List) objW;
                this.W = c5790lW2;
                this.S = c1876Sa3;
                this.T = list;
                this.V = 4;
                objW2 = vx3.W(this);
                if (objW2 == xu) {
                    return xu;
                }
                c5790lW3 = c5790lW2;
            } else {
                if (i3 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.T;
                c1876Sa3 = (C1876Sa2) this.S;
                c5790lW3 = (C5790lW1) this.W;
                Gg3.i(obj);
                objW2 = obj;
            }
            return new C4179fV0(c5790lW3, c1876Sa3, list, (C5320jk2) objW2);
        }
        Gg3.i(obj);
        WU wu = (WU) this.W;
        WX wxC = AbstractC5030if3.c(wu, null, new C6857pV0(str4, this.Y, null), 3);
        vxC = AbstractC5030if3.c(wu, null, new C6589oV0(this.Z, this.a0, null), 3);
        vxC2 = AbstractC5030if3.c(wu, null, new C7392rV0(this.b0, null), 3);
        this.W = vxC;
        this.S = vxC2;
        this.V = 1;
        objA = wxC.A(this);
        if (objA == xu) {
            return xu;
        }
        C5790lW1 c5790lW4 = (C5790lW1) objA;
        String str6 = (String) AbstractC6552oM.K(c5790lW4.d);
        String strJ = str6 == null ? AbstractC3708dj.j(str4, "/sitemap.xml") : str6;
        FS2 fs2 = FS2.a;
        this.W = vxC;
        this.S = vxC2;
        this.T = c5790lW4;
        this.U = strJ;
        this.V = 2;
        objH = AbstractC5030if3.h(AbstractC5651l00.b, new C9526zS2(strJ, null), this);
        if (objH == xu) {
            return xu;
        }
        str = strJ;
        c5790lW1 = c5790lW4;
        vx = vxC;
        abstractC7382rS2 = (AbstractC7382rS2) objH;
        if (abstractC7382rS2 instanceof C6847pS2) {
            c6847pS2 = (C6847pS2) abstractC7382rS2;
            str2 = c6847pS2.a;
            i = 0;
            i2 = 0;
            while (true) {
                I = AbstractC5868ln2.I(i2, str2, "<loc", true);
                if (I >= 0) {
                    break;
                    break;
                }
                i++;
                i2 = I + 4;
            }
            if (i == 0) {
                lowerCase = c6847pS2.c.toLowerCase(Locale.ROOT);
                if (str2.length() > 0) {
                    z = false;
                } else {
                    z = false;
                }
                if (AbstractC5868ln2.x(lowerCase, "gzip", false)) {
                    str3 = "gzip file hai, XML nahi";
                } else {
                    str3 = "gzip file hai, XML nahi";
                }
                c1876Sa2 = new C1876Sa2(0, 44, str, str3, false, false, false);
                vx2 = vx;
            } else {
                vx2 = vx;
                c1876Sa2 = new C1876Sa2(i, 16, str, null, true, AbstractC5868ln2.x(str2, "<sitemapindex", true), c6847pS2.b);
            }
        } else {
            vx2 = vx;
            c1876Sa2 = new C1876Sa2(0, 62, null, null, false, false, false);
        }
        c1876Sa3 = c1876Sa2;
        this.W = vxC2;
        this.S = c5790lW1;
        this.T = c1876Sa3;
        this.U = null;
        this.V = 3;
        objW = vx2.W(this);
        if (objW == xu) {
            return xu;
        }
        vx3 = vxC2;
        c5790lW2 = c5790lW1;
        list = (List) objW;
        this.W = c5790lW2;
        this.S = c1876Sa3;
        this.T = list;
        this.V = 4;
        objW2 = vx3.W(this);
        if (objW2 == xu) {
            return xu;
        }
        c5790lW3 = c5790lW2;
        return new C4179fV0(c5790lW3, c1876Sa3, list, (C5320jk2) objW2);
    }
}
