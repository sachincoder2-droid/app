package defpackage;

import android.net.Uri;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: iU2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4981iU2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Uri S;
    public final /* synthetic */ C7658sU2 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4981iU2(Uri uri, C7658sU2 c7658sU2, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = uri;
        this.T = c7658sU2;
        this.U = str;
        this.V = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4981iU2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4981iU2(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C9036xd1 c9036xd1C;
        C9036xd1 c9036xd1F;
        Gg3.i(obj);
        C7658sU2 c7658sU2 = this.T;
        Uri uri = this.S;
        if (uri != null && (c9036xd1F = c7658sU2.f.f(uri)) != null) {
            return c9036xd1F;
        }
        C3520d20 c3520d20 = C7658sU2.o;
        c7658sU2.getClass();
        String str = this.U;
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        Uri uriB = C8868x02.b();
        EnumC8768wd1 enumC8768wd1C = EnumC8768wd1.O;
        C9304yd1 c9304yd1 = c7658sU2.f;
        if (uriB == null || !C7658sU2.q(str)) {
            String str2 = this.V;
            if (!AbstractC8011tn2.o(str2) || !AbstractC5868ln2.x(lowerCase, "screenshot", false)) {
                List list = C9304yd1.b;
                enumC8768wd1C = Y03.c(str2);
            }
            c9036xd1C = c9304yd1.c(str, enumC8768wd1C);
        } else {
            C9036xd1 c9036xd1F2 = c9304yd1.f(uriB);
            if (c9036xd1F2 != null) {
                return c9036xd1F2;
            }
            c9036xd1C = c9304yd1.c(str, enumC8768wd1C);
        }
        return c9036xd1C;
    }
}
