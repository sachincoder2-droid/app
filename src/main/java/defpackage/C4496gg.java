package defpackage;

import java.io.File;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: gg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4496gg extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public long S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ String V;
    public final /* synthetic */ C6102mg W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4496gg(String str, C6102mg c6102mg, boolean z, String str2, String str3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = str;
        this.W = c6102mg;
        this.X = z;
        this.Y = str2;
        this.Z = str3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4496gg) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4496gg c4496gg = new C4496gg(this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
        c4496gg.U = obj;
        return c4496gg;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object c2317Wh;
        long j;
        LinkedHashMap linkedHashMap;
        Object nu1;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.U;
            String str = this.V;
            if (str == null || AbstractC8011tn2.o(str)) {
                return new C2317Wh(1);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            C6102mg c6102mg = this.W;
            Object obj2 = c6102mg.c;
            String str2 = this.V;
            String str3 = this.Y;
            synchronized (obj2) {
                try {
                    HashSet hashSet = AbstractC2629Zh.a;
                    String str4 = c6102mg.i;
                    c2317Wh = null;
                    String string = str2 != null ? AbstractC5868ln2.s0(str2).toString() : null;
                    String str5 = "";
                    if (string == null) {
                        string = "";
                    }
                    String string2 = str4 != null ? AbstractC5868ln2.s0(str4).toString() : null;
                    if (string2 != null) {
                        str5 = string2;
                    }
                    boolean z = false;
                    if (string.length() != 0 && str5.length() != 0 && (string.equals(str5) || AbstractC8011tn2.u(string, str5, false) || AbstractC8011tn2.u(str5, string, false))) {
                        z = true;
                    }
                    if (z && AbstractC2894ag3.b(str3, c6102mg.j) && jCurrentTimeMillis - c6102mg.k < 3000) {
                        c2317Wh = c6102mg.l;
                    } else if (z) {
                        c2317Wh = new C2317Wh(7);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (c2317Wh != null) {
                return c2317Wh;
            }
            C6102mg c6102mg2 = this.W;
            this.U = wu;
            this.S = jCurrentTimeMillis;
            this.T = 1;
            obj = c6102mg2.b(this);
            if (obj == xu) {
                return xu;
            }
            j = jCurrentTimeMillis;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.S;
            Gg3.i(obj);
        }
        List list = (List) obj;
        C6102mg c6102mg3 = this.W;
        synchronized (c6102mg3.c) {
            LinkedHashMap linkedHashMap2 = c6102mg3.f;
            linkedHashMap = new LinkedHashMap(PU0.f(linkedHashMap2.size()));
            for (Object obj3 : linkedHashMap2.entrySet()) {
                linkedHashMap.put(((Map.Entry) obj3).getKey(), ((C2621Zf) ((Map.Entry) obj3).getValue()).b);
            }
        }
        String str6 = this.V;
        String str7 = this.Y;
        String str8 = this.Z;
        C6102mg c6102mg4 = this.W;
        try {
            HashSet hashSet2 = AbstractC2629Zh.a;
            nu1 = AbstractC2629Zh.c(str6, str7, str8, list, linkedHashMap, c6102mg4.a.getPackageName());
        } catch (Throwable th2) {
            nu1 = new NU1(th2);
        }
        if (OU1.a(nu1) != null) {
            nu1 = new C2317Wh(1);
        }
        AbstractC2525Yh abstractC2525Yh = (AbstractC2525Yh) nu1;
        if (!this.X) {
            return abstractC2525Yh;
        }
        C6102mg c6102mg5 = this.W;
        Object obj4 = c6102mg5.c;
        String str9 = this.V;
        String str10 = this.Y;
        synchronized (obj4) {
            c6102mg5.i = str9;
            c6102mg5.j = str10;
            c6102mg5.k = j;
            c6102mg5.l = abstractC2525Yh;
        }
        if (abstractC2525Yh instanceof C2421Xh) {
            File file = AbstractC3806e6.a;
            C2421Xh c2421Xh = (C2421Xh) abstractC2525Yh;
            String strP0 = AbstractC5868ln2.p0(30, c2421Xh.b);
            String strP1 = AbstractC5868ln2.p0(30, this.Y);
            String str11 = c2421Xh.a.a;
            String str12 = this.Z;
            StringBuilder sbN = AbstractC0094Ax.n("APPS gate asked=\"", strP0, "\" model=\"", strP1, "\" -> ");
            sbN.append(str11);
            sbN.append(" (was ");
            sbN.append(str12);
            sbN.append(")");
            AbstractC3806e6.c(sbN.toString());
        } else if ((abstractC2525Yh instanceof C2317Wh) && ((C2317Wh) abstractC2525Yh).a == 6) {
            File file2 = AbstractC3806e6.a;
            AbstractC0094Ax.v("APPS gate model=\"", AbstractC5868ln2.p0(30, this.Y), "\" -> kept reason=model_mentioned");
        }
        return abstractC2525Yh;
    }
}
