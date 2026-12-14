package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: kj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5582kj0 {
    public static final C5582kj0 a = new C5582kj0();
    public static final C2544Yl2 b;
    public static final ZN1 c;
    public static final C3639dU d;
    public static volatile C2020Tk2 e;
    public static final ArrayList f;
    public static final Object g;

    static {
        C2544Yl2 c2544Yl2A = U63.a(C4244fj0.a);
        b = c2544Yl2A;
        c = new ZN1(c2544Yl2A);
        d = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.a));
        f = new ArrayList();
        g = new Object();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:180|89|(1:91)(9:182|93|(4:96|(2:98|193)(1:194)|99|94)|192|102|(5:105|(1:107)(1:108)|(3:196|110|199)(1:198)|197|103)|195|111|112)|118|(1:120)|121|(2:123|2c2)|135|(1:215)(1:138)) */
    /* JADX WARN: Code duplicated, block: B:144:0x033b A[Catch: all -> 0x033f, TryCatch #4 {all -> 0x033f, blocks: (B:142:0x0324, B:144:0x033b, B:147:0x0341), top: B:188:0x0324 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0363  */
    /* JADX WARN: Code duplicated, block: B:154:0x0368  */
    /* JADX WARN: Code duplicated, block: B:158:0x038a A[Catch: all -> 0x038e, TryCatch #2 {all -> 0x038e, blocks: (B:156:0x0373, B:158:0x038a, B:161:0x0391), top: B:184:0x0373 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:166:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:169:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:184:0x0373 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x0324 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0194  */
    /* JADX WARN: Code duplicated, block: B:63:0x019d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x027c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0282, code lost:
    
        r0 = new defpackage.NU1(r0);
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:138:0x0315 -> B:139:0x0316). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(android.content.Context r17, defpackage.InterfaceC4174fU r18) {
        /*
            Method dump skipped, instruction units count: 1037
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C5582kj0.a(android.content.Context, fU):java.lang.Object");
    }

    public static void b() {
        C2020Tk2 c2020Tk2;
        synchronized (g) {
            c2020Tk2 = e;
            e = null;
        }
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        C2544Yl2 c2544Yl2 = b;
        if (c2544Yl2.getValue() instanceof C4512gj0) {
            C3976ej0 c3976ej0 = new C3976ej0(EnumC3441cj0.S);
            c2544Yl2.getClass();
            c2544Yl2.j(null, c3976ej0);
            c((InterfaceC4780hj0) c2544Yl2.getValue());
        }
    }

    public static void c(InterfaceC4780hj0 interfaceC4780hj0) {
        List listQ0;
        synchronized (g) {
            ArrayList arrayList = f;
            listQ0 = AbstractC6552oM.q0(arrayList);
            arrayList.clear();
        }
        Iterator it = listQ0.iterator();
        while (it.hasNext()) {
            ((InterfaceC0139Bi0) it.next()).k(interfaceC4780hj0);
        }
    }

    public static int d(Context context) {
        C9561zb0 c9561zb0 = C9561zb0.a;
        ArrayList arrayListC = C9561zb0.c();
        int i = 0;
        if (arrayListC.isEmpty()) {
            return 0;
        }
        String strG = AbstractC3399ca3.g(arrayListC);
        C2634Zi0 c2634Zi0C = AbstractC2983b13.c(context);
        ArrayList<C3174bj0> arrayListC2 = AbstractC3934ea3.c(context, 1500);
        if (!arrayListC2.isEmpty()) {
            for (C3174bj0 c3174bj0 : arrayListC2) {
                C2906aj0 c2906aj0 = (C2906aj0) c2634Zi0C.b.get(Long.valueOf(c3174bj0.a));
                if (c2906aj0 == null || c2906aj0.a != c3174bj0.d || !AbstractC2894ag3.b(c2906aj0.b, strG) || !AbstractC2894ag3.b(c2634Zi0C.a, "yunet640-sfacew8-v1")) {
                    i++;
                    if (i < 0) {
                        AbstractC6820pM.p();
                        throw null;
                    }
                }
            }
        }
        return i;
    }

    public static final C3976ej0 e(EnumC3441cj0 enumC3441cj0) {
        C3976ej0 c3976ej0 = new C3976ej0(enumC3441cj0);
        C2544Yl2 c2544Yl2 = b;
        c2544Yl2.getClass();
        c2544Yl2.j(null, c3976ej0);
        return c3976ej0;
    }

    public static void f(Context context, InterfaceC0139Bi0 interfaceC0139Bi0) {
        Context applicationContext = context.getApplicationContext();
        synchronized (g) {
            f.add(interfaceC0139Bi0);
            C2020Tk2 c2020Tk2 = e;
            if (c2020Tk2 == null || !c2020Tk2.c()) {
                e = AbstractC5030if3.f(d, null, 0, new C5314jj0(applicationContext, null), 3);
            }
        }
    }
}
