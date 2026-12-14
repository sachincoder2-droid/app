package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class Sh3 {
    public static final Object a(InterfaceC4174fU interfaceC4174fU, InterfaceC9576ze0 interfaceC9576ze0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC9308ye0[] interfaceC9308ye0Arr) {
        RM rm = new RM(null, interfaceC9576ze0, interfaceC0035Ai0, interfaceC0659Gi0, interfaceC9308ye0Arr);
        C0019Ae0 c0019Ae0 = new C0019Ae0(interfaceC4174fU.h(), interfaceC4174fU, 0);
        Object objF = Cc3.f(c0019Ae0, c0019Ae0, rm);
        return objF == XU.O ? objF : UG2.a;
    }

    public static void b(String str, StringBuilder sb, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        sb.append("## ");
        sb.append(str);
        sb.append('\n');
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0119Bd0 c0119Bd0 = (C0119Bd0) it.next();
            sb.append("- ");
            sb.append(c0119Bd0.b);
            sb.append(": ");
            sb.append(c0119Bd0.c);
            sb.append('\n');
        }
    }
}
