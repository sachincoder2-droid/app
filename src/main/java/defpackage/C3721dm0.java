package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: dm0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3721dm0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5594km0 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ List U;
    public final /* synthetic */ List V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3721dm0(C5594km0 c5594km0, String str, List list, ArrayList arrayList, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5594km0;
        this.T = str;
        this.U = list;
        this.V = arrayList;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3721dm0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3721dm0(this.S, this.T, this.U, (ArrayList) this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        List list = C5594km0.e;
        C5594km0 c5594km0 = this.S;
        c5594km0.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = this.V.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            A5 a5 = (A5) it.next();
            C3186bm0 c3186bm0F = c5594km0.f();
            String str = a5.a;
            String str2 = this.T;
            boolean z = c3186bm0F.h(str2, str) != null;
            String str3 = a5.a;
            if (!z || this.U.contains(str3)) {
                String str4 = a5.b;
                int length = str4.length();
                String str5 = a5.c;
                if (length != 0) {
                    String strH = c5594km0.f().h(str2, str3);
                    if (strH == null) {
                        arrayList2.add(str3.concat(": local copy me hai hi nahi"));
                    } else {
                        S53 s53F = Ki3.f(strH, str4, str5, false);
                        if (s53F instanceof A40) {
                            A40 a40 = (A40) s53F;
                            if (c5594km0.f().n(str2, str3, a40.c)) {
                                StringBuilder sbI = AbstractC6079mb1.i(str3, " line ");
                                sbI.append(a40.e);
                                arrayList.add(sbI.toString());
                            } else {
                                arrayList2.add(str3.concat(": save nahi hui"));
                            }
                        } else if (s53F instanceof B40) {
                            arrayList2.add(str3.concat(": agent ne jo purana code quote kiya wo file me mila nahi"));
                        } else if (s53F instanceof C9422z40) {
                            StringBuilder sbI2 = AbstractC6079mb1.i(str3, ": wo snippet ");
                            sbI2.append(((C9422z40) s53F).c);
                            sbI2.append(" jagah hai, isliye kuch nahi badla");
                            arrayList2.add(sbI2.toString());
                        } else if (s53F instanceof C40) {
                            arrayList2.add(str3.concat(": purana aur naya code ek jaisa tha"));
                        }
                    }
                } else if (z) {
                    arrayList2.add(str3 + ": pehle se hai, nayi banane se mana kiya");
                } else if (c5594km0.f().n(str2, str3, str5)) {
                    arrayList.add("nayi file: ".concat(str3));
                } else {
                    arrayList2.add(str3.concat(": likhi nahi ja saki"));
                }
            } else {
                arrayList2.add(str3 + ": ye file agent ko di hi nahi gayi thi, isliye chhodi");
            }
        }
        if (arrayList.isEmpty()) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Kuch bhi apply nahi hua:\n", AbstractC6552oM.Q(arrayList2, "\n", null, null, null, 62), "\n\nKaam thoda alag tarike se batao, ya file khud padh ke github_edit_file se karo."), false);
        }
        StringBuilder sb = new StringBuilder(AbstractC1329Mu.g("Local copy me ", arrayList.size(), " badlaav ho gaye:\n"));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            AbstractC2951au1.i("  ", (String) it2.next(), "\n", sb);
        }
        if (!arrayList2.isEmpty()) {
            sb.append("\nYe nahi ho paye:\n");
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                AbstractC2951au1.i("  ", (String) it3.next(), "\n", sb);
            }
        }
        sb.append("\nAbhi sab phone pe hai, GitHub pe kuch nahi gaya. github_local_changes se padh ke user ko sunao, phir haan mile to github_push_changes.");
        return AbstractC0094Ax.r("success", "message", sb.toString(), true);
    }
}
