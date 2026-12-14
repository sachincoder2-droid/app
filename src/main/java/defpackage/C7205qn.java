package defpackage;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: qn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7205qn {
    public static final C7205qn a = new C7205qn();
    public static final HashSet b = new HashSet();
    public static final C2544Yl2 c;
    public static final C2544Yl2 d;

    static {
        C2544Yl2 c2544Yl2A = U63.a(V50.O);
        c = c2544Yl2A;
        d = c2544Yl2A;
    }

    public static void a(String str) {
        HashSet hashSet = b;
        synchronized (hashSet) {
            if (hashSet.remove(str)) {
                C2544Yl2 c2544Yl2 = c;
                Set setT0 = AbstractC6552oM.t0(hashSet);
                c2544Yl2.getClass();
                c2544Yl2.j(null, setT0);
            }
        }
    }

    public static boolean b(String str) {
        boolean z;
        HashSet hashSet = b;
        synchronized (hashSet) {
            if (hashSet.add(str)) {
                C2544Yl2 c2544Yl2 = c;
                Set setT0 = AbstractC6552oM.t0(hashSet);
                c2544Yl2.getClass();
                c2544Yl2.j(null, setT0);
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, C4 c4, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C6401nn c6401nn;
        C7205qn c7205qn;
        if (interfaceC4174fU instanceof C6401nn) {
            c6401nn = (C6401nn) interfaceC4174fU;
            int i = c6401nn.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6401nn.V = i - Integer.MIN_VALUE;
            } else {
                c6401nn = new C6401nn(this, interfaceC4174fU);
            }
        } else {
            c6401nn = new C6401nn(this, interfaceC4174fU);
        }
        Object objK = c6401nn.T;
        Object obj = XU.O;
        int i2 = c6401nn.V;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c6401nn.S;
            c7205qn = c6401nn.R;
            try {
                Gg3.i(objK);
                c7205qn.getClass();
                a(str);
                return objK;
            } catch (Throwable th) {
                th = th;
                c7205qn.getClass();
                a(str);
                throw th;
            }
        }
        Gg3.i(objK);
        if (!b(str)) {
            return null;
        }
        try {
            c6401nn.R = this;
            c6401nn.S = str;
            c6401nn.V = 1;
            objK = c4.k(c6401nn);
            if (objK == obj) {
                return obj;
            }
            c7205qn = this;
            c7205qn.getClass();
            a(str);
            return objK;
        } catch (Throwable th2) {
            th = th2;
            c7205qn = this;
            c7205qn.getClass();
            a(str);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [i7] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [Bi0] */
    /* JADX WARN: Type inference failed for: r9v7 */
    public final Object d(String str, C4883i7 c4883i7, InterfaceC4174fU interfaceC4174fU) {
        C6669on c6669on;
        ?? r9;
        C7205qn c7205qn;
        C6937pn c6937pn;
        if (interfaceC4174fU instanceof C6669on) {
            c6669on = (C6669on) interfaceC4174fU;
            int i = c6669on.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6669on.W = i - Integer.MIN_VALUE;
            } else {
                c6669on = new C6669on(this, interfaceC4174fU);
            }
        } else {
            c6669on = new C6669on(this, interfaceC4174fU);
        }
        Object objK = c6669on.U;
        XU xu = XU.O;
        int i2 = c6669on.W;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    InterfaceC0139Bi0 interfaceC0139Bi0 = c6669on.T;
                    String str2 = c6669on.S;
                    C7205qn c7205qn2 = c6669on.R;
                    Gg3.i(objK);
                    r9 = interfaceC0139Bi0;
                    str = str2;
                    c7205qn = c7205qn2;
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c6669on.S;
                    C7205qn c7205qn3 = c6669on.R;
                    Gg3.i(objK);
                    c4883i7 = c7205qn3;
                }
                c4883i7.getClass();
                a(str);
                return objK;
            }
            Gg3.i(objK);
            r9 = c4883i7;
            c7205qn = this;
            do {
                c7205qn.getClass();
                if (b(str)) {
                    c6669on.R = c7205qn;
                    c6669on.S = str;
                    c6669on.T = null;
                    c6669on.W = 2;
                    objK = r9.k(c6669on);
                    c4883i7 = c7205qn;
                    if (objK == xu) {
                        return xu;
                    }
                    c4883i7.getClass();
                    a(str);
                    return objK;
                }
                c6937pn = new C6937pn(str, null);
                c6669on.R = c7205qn;
                c6669on.S = str;
                c6669on.T = r9;
                c6669on.W = 1;
            } while (AbstractC7301r83.e(d, c6937pn, c6669on) != xu);
            return xu;
        } catch (Throwable th) {
            c4883i7.getClass();
            a(str);
            throw th;
        }
    }
}
