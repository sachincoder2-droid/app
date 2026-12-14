package defpackage;

import java.io.File;
import java.util.Locale;

/* JADX INFO: renamed from: Dc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0324Dc1 implements InterfaceC9576ze0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C2195Vc1 P;

    public /* synthetic */ C0324Dc1(C2195Vc1 c2195Vc1, int i) {
        this.O = i;
        this.P = c2195Vc1;
    }

    @Override // defpackage.InterfaceC9576ze0
    public final Object p(Object obj, InterfaceC4174fU interfaceC4174fU) {
        UG2 ug2 = UG2.a;
        C2195Vc1 c2195Vc1 = this.P;
        switch (this.O) {
            case 0:
                GB2 gb2 = (GB2) obj;
                GB2 gb3 = c2195Vc1.D;
                if (gb3 != null && gb2 != gb3) {
                    File file = AbstractC3806e6.a;
                    String strName = gb3.name();
                    Locale locale = Locale.ROOT;
                    AbstractC3806e6.c("WALLPAPER tier " + strName.toLowerCase(locale) + " -> " + gb2.name().toLowerCase(locale) + ", asking again");
                    c2195Vc1.f(true);
                }
                break;
            case 1:
                C7866tF2 c7866tF2 = (C7866tF2) obj;
                C7866tF2 c7866tF3 = c2195Vc1.E;
                if (c7866tF3 != null && !AbstractC2894ag3.b(c7866tF2, c7866tF3)) {
                    AbstractC3806e6.c("WALLPAPER selection changed, asking again");
                    c2195Vc1.f(true);
                }
                break;
            case 2:
                c2195Vc1.u = (EnumC5004ia1) obj;
                c2195Vc1.e();
                break;
            case 3:
                c2195Vc1.v = (EnumC6382ni1) obj;
                c2195Vc1.e();
                break;
            default:
                c2195Vc1.w = ((Number) obj).floatValue();
                break;
        }
        return ug2;
    }
}
