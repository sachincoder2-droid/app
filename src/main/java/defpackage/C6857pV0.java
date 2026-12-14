package defpackage;

import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: renamed from: pV0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6857pV0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6857pV0(String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = str;
        this.U = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6857pV0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6857pV0(this.T, this.U, interfaceC4174fU);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            FS2 fs2 = FS2.a;
            String strH = NK.h(new StringBuilder(), this.T, "/robots.txt");
            this.S = 1;
            obj = fs2.d(strH, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        String str = (String) obj;
        boolean z = false;
        if (str == null) {
            return new C5790lW1(false, false, false, Q50.O);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<String> arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        boolean zB = false;
        boolean z2 = false;
        for (String str2 : AbstractC5868ln2.S(str)) {
            String string = AbstractC5868ln2.s0(AbstractC5868ln2.l0(str2, '#', str2)).toString();
            int iK = AbstractC5868ln2.K(string, ':', 0, false, 6);
            if (iK > 0) {
                String lowerCase = AbstractC5868ln2.s0(string.substring(0, iK)).toString().toLowerCase(Locale.ROOT);
                String string2 = AbstractC5868ln2.s0(string.substring(iK + 1)).toString();
                switch (lowerCase.hashCode()) {
                    case 92906313:
                        if (lowerCase.equals("allow") && zB && string2.length() > 0) {
                            arrayList3.add(string2);
                        }
                        z2 = false;
                        break;
                    case 271239035:
                        if (lowerCase.equals("disallow") && zB && string2.length() > 0) {
                            arrayList2.add(string2);
                        }
                        z2 = false;
                        break;
                    case 486342275:
                        if (lowerCase.equals("user-agent")) {
                            zB = z2 ? zB || AbstractC2894ag3.b(string2, "*") : AbstractC2894ag3.b(string2, "*");
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        break;
                    case 2100014261:
                        if (lowerCase.equals("sitemap") && AbstractC8011tn2.u(string2, "http", false)) {
                            arrayList.add(string2);
                        }
                        z2 = false;
                        break;
                    default:
                        z2 = false;
                        break;
                }
            }
        }
        String str3 = this.U;
        if (AbstractC8011tn2.o(str3)) {
            str3 = "/";
        }
        int iB = Og3.b(str3, arrayList2);
        boolean z3 = iB >= 0 && iB > Og3.b(str3, arrayList3);
        if (!arrayList2.isEmpty()) {
            for (String str4 : arrayList2) {
                if (AbstractC2894ag3.b(str4, "/") || AbstractC2894ag3.b(str4, "/*")) {
                    if (arrayList3.isEmpty()) {
                        z = true;
                    }
                }
            }
        }
        return new C5790lW1(true, z, z3, AbstractC6552oM.C(arrayList));
    }
}
