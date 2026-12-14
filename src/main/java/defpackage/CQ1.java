package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class CQ1 {
    public final long a;
    public final InterfaceC0035Ai0 b;
    public final HashMap c;
    public volatile int d;

    public CQ1(int i) {
        long j = (i & 1) != 0 ? 3000L : 0L;
        C0828Hy1 c0828Hy1 = C0828Hy1.e0;
        this.a = j;
        this.b = c0828Hy1;
        this.c = new HashMap();
    }

    public static JSONObject a(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList(jSONObject.length());
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            arrayList.add(itKeys.next());
        }
        return new JSONObject(jSONObject, (String[]) arrayList.toArray(new String[0]));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0073 A[Catch: all -> 0x00ed, TryCatch #2 {, blocks: (B:22:0x0057, B:23:0x006d, B:25:0x0073, B:27:0x0081, B:29:0x008b, B:30:0x008f, B:33:0x009c), top: B:56:0x0057 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x009a  */
    /* JADX WARN: Code duplicated, block: B:33:0x009c A[Catch: all -> 0x00ed, TRY_LEAVE, TryCatch #2 {, blocks: (B:22:0x0057, B:23:0x006d, B:25:0x0073, B:27:0x0081, B:29:0x008b, B:30:0x008f, B:33:0x009c), top: B:56:0x0057 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00eb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00c8 -> B:42:0x00d1). Please report as a decompilation issue!!! */
    public final Object b(String str, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        AQ1 aq1;
        CQ1 cq1;
        String str2;
        AQ1 aq2;
        CQ1 cq2;
        InterfaceC0139Bi0 interfaceC0139Bi1;
        Iterator it;
        C9249yQ1 c9249yQ1;
        C9249yQ1 c9249yQ2;
        Object objA;
        CQ1 cq3;
        InterfaceC0139Bi0 interfaceC0139Bi2;
        CQ1 cq4;
        String str3;
        C9249yQ1 c9249yQ3;
        if (interfaceC4174fU instanceof AQ1) {
            aq1 = (AQ1) interfaceC4174fU;
            int i = aq1.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                aq1.X = i - Integer.MIN_VALUE;
                cq1 = this;
            } else {
                cq1 = this;
                aq1 = new AQ1(cq1, interfaceC4174fU);
            }
        } else {
            cq1 = this;
            aq1 = new AQ1(cq1, interfaceC4174fU);
        }
        Object objC = aq1.V;
        XU xu = XU.O;
        int i2 = aq1.X;
        if (i2 == 0) {
            Gg3.i(objC);
            str2 = str;
            aq2 = aq1;
            cq2 = cq1;
            interfaceC0139Bi1 = interfaceC0139Bi0;
            while (true) {
                synchronized (cq2.c) {
                    long jLongValue = ((Number) cq2.b.a()).longValue();
                    it = cq2.c.values().iterator();
                    while (it.hasNext()) {
                        c9249yQ3 = (C9249yQ1) it.next();
                        if (c9249yQ3.b < 0 && jLongValue - c9249yQ3.b > cq2.a) {
                            it.remove();
                        }
                    }
                    c9249yQ1 = (C9249yQ1) cq2.c.get(str2);
                    if (c9249yQ1 != null) {
                        c9249yQ2 = c9249yQ1;
                    } else {
                        c9249yQ1 = new C9249yQ1(Th3.a());
                        cq2.c.put(str2, c9249yQ1);
                        c9249yQ2 = null;
                    }
                }
                if (c9249yQ2 != null) {
                    cq2.d++;
                    InterfaceC4414gN interfaceC4414gN = c9249yQ2.a;
                    aq2.R = cq2;
                    aq2.S = str2;
                    aq2.T = interfaceC0139Bi1;
                    aq2.U = cq2;
                    aq2.X = 1;
                    objA = ((C4682hN) interfaceC4414gN).A(aq2);
                    if (objA == xu) {
                        return xu;
                    }
                    cq3 = cq2;
                    interfaceC0139Bi2 = interfaceC0139Bi1;
                    aq1 = aq2;
                    cq4 = cq3;
                    str3 = str2;
                    objC = objA;
                    cq4.getClass();
                    return a((JSONObject) objC);
                }
                aq2.R = null;
                aq2.S = null;
                aq2.T = null;
                aq2.U = null;
                aq2.X = 2;
                objC = cq2.c(str2, c9249yQ1, interfaceC0139Bi1, aq2);
                if (objC == xu) {
                    return xu;
                }
            }
            return objC;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objC);
            return objC;
        }
        cq4 = aq1.U;
        interfaceC0139Bi2 = aq1.T;
        str3 = aq1.S;
        cq3 = aq1.R;
        try {
            Gg3.i(objC);
        } catch (C9517zQ1 unused) {
            aq2 = aq1;
            interfaceC0139Bi1 = interfaceC0139Bi2;
            str2 = str3;
            cq2 = cq3;
            while (true) {
                synchronized (cq2.c) {
                    long jLongValue2 = ((Number) cq2.b.a()).longValue();
                    it = cq2.c.values().iterator();
                    while (it.hasNext()) {
                        c9249yQ3 = (C9249yQ1) it.next();
                        if (c9249yQ3.b < 0) {
                        }
                    }
                    c9249yQ1 = (C9249yQ1) cq2.c.get(str2);
                    if (c9249yQ1 != null) {
                        c9249yQ2 = c9249yQ1;
                    } else {
                        c9249yQ1 = new C9249yQ1(Th3.a());
                        cq2.c.put(str2, c9249yQ1);
                        c9249yQ2 = null;
                    }
                    if (c9249yQ2 != null) {
                        cq2.d++;
                        try {
                            InterfaceC4414gN interfaceC4414gN2 = c9249yQ2.a;
                            aq2.R = cq2;
                            aq2.S = str2;
                            aq2.T = interfaceC0139Bi1;
                            aq2.U = cq2;
                            aq2.X = 1;
                            objA = ((C4682hN) interfaceC4414gN2).A(aq2);
                            if (objA == xu) {
                                return xu;
                            }
                            cq3 = cq2;
                            interfaceC0139Bi2 = interfaceC0139Bi1;
                            aq1 = aq2;
                            cq4 = cq3;
                            str3 = str2;
                            objC = objA;
                        } catch (C9517zQ1 unused2) {
                        }
                    } else {
                        aq2.R = null;
                        aq2.S = null;
                        aq2.T = null;
                        aq2.U = null;
                        aq2.X = 2;
                        objC = cq2.c(str2, c9249yQ1, interfaceC0139Bi1, aq2);
                        if (objC == xu) {
                            return xu;
                        }
                    }
                }
            }
            return objC;
        }
        cq4.getClass();
        return a((JSONObject) objC);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x007c A[Catch: all -> 0x0082, TRY_LEAVE, TryCatch #2 {, blocks: (B:34:0x0074, B:36:0x007c), top: B:60:0x0074 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x009a A[Catch: all -> 0x00a0, TRY_LEAVE, TryCatch #0 {, blocks: (B:47:0x0092, B:49:0x009a), top: B:58:0x0092 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0092 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, C9249yQ1 c9249yQ1, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        BQ1 bq1;
        CQ1 cq1;
        if (interfaceC4174fU instanceof BQ1) {
            bq1 = (BQ1) interfaceC4174fU;
            int i = bq1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                bq1.W = i - Integer.MIN_VALUE;
            } else {
                bq1 = new BQ1(this, interfaceC4174fU);
            }
        } else {
            bq1 = new BQ1(this, interfaceC4174fU);
        }
        Object objK = bq1.U;
        Object obj = XU.O;
        int i2 = bq1.W;
        if (i2 == 0) {
            Gg3.i(objK);
            try {
                bq1.R = this;
                bq1.S = str;
                bq1.T = c9249yQ1;
                bq1.W = 1;
                objK = interfaceC0139Bi0.k(bq1);
                if (objK == obj) {
                    return obj;
                }
                cq1 = this;
            } catch (CancellationException e) {
                e = e;
                cq1 = this;
                synchronized (cq1.c) {
                    if (cq1.c.get(str) == c9249yQ1) {
                        cq1.c.remove(str);
                    }
                    ((C4682hN) c9249yQ1.a).v0(new C9517zQ1());
                    throw e;
                }
            } catch (Throwable th) {
                th = th;
                cq1 = this;
                synchronized (cq1.c) {
                    if (cq1.c.get(str) == c9249yQ1) {
                        cq1.c.remove(str);
                    }
                    ((C4682hN) c9249yQ1.a).v0(th);
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c9249yQ1 = bq1.T;
            str = bq1.S;
            cq1 = bq1.R;
            try {
                Gg3.i(objK);
            } catch (CancellationException e2) {
                e = e2;
                synchronized (cq1.c) {
                    if (cq1.c.get(str) == c9249yQ1) {
                        cq1.c.remove(str);
                    }
                }
                ((C4682hN) c9249yQ1.a).v0(new C9517zQ1());
                throw e;
            } catch (Throwable th2) {
                th = th2;
                synchronized (cq1.c) {
                    if (cq1.c.get(str) == c9249yQ1) {
                        cq1.c.remove(str);
                    }
                }
                ((C4682hN) c9249yQ1.a).v0(th);
                throw th;
            }
        }
        JSONObject jSONObject = (JSONObject) objK;
        cq1.getClass();
        JSONObject jSONObjectA = a(jSONObject);
        c9249yQ1.b = ((Number) cq1.b.a()).longValue();
        ((C4682hN) c9249yQ1.a).j0(jSONObjectA);
        return jSONObject;
    }
}
