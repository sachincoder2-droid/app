package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: ze2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9578ze2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C0853Ie2 S;
    public Iterator T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ C0853Ie2 W;
    public final /* synthetic */ Set X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9578ze2(C0853Ie2 c0853Ie2, ConcurrentHashMap.KeySetView keySetView, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.W = c0853Ie2;
        this.X = keySetView;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9578ze2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9578ze2 c9578ze2 = new C9578ze2(this.W, (ConcurrentHashMap.KeySetView) this.X, interfaceC4174fU);
        c9578ze2.V = obj;
        return c9578ze2;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00be  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v7, types: [WU] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        ?? r1;
        Map map;
        C0853Ie2 c0853Ie2;
        ?? r5;
        Iterator it;
        String str;
        C1630Pr0 c1630Pr0;
        WU wu;
        XU xu = XU.O;
        ?? r2 = this.U;
        UG2 ug2 = UG2.a;
        boolean z = true;
        try {
            if (r2 != 0) {
                if (r2 == 1) {
                    WU wu2 = (WU) this.V;
                    Gg3.i(obj);
                    wu = wu2;
                } else {
                    if (r2 == 2) {
                        WU wu3 = (WU) this.V;
                        Gg3.i(obj);
                        r2 = wu3;
                        nu1 = (Map) obj;
                        r1 = r2;
                        if (nu1 instanceof NU1) {
                            nu1 = null;
                        }
                        map = (Map) nu1;
                        if (map == null) {
                            map = R50.O;
                        }
                        if (this.W.l == this.X) {
                            Collection collectionValues = map.values();
                            c0853Ie2 = this.W;
                            r5 = r1;
                            it = collectionValues.iterator();
                        }
                        return ug2;
                    }
                    if (r2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = this.T;
                    c0853Ie2 = this.S;
                    r5 = (WU) this.V;
                    Gg3.i(obj);
                }
                while (it.hasNext()) {
                    C5911ly1 c5911ly1 = (C5911ly1) it.next();
                    str = (String) c5911ly1.O;
                    c1630Pr0 = (C1630Pr0) c5911ly1.P;
                    this.V = r5;
                    this.S = c0853Ie2;
                    this.T = it;
                    this.U = 3;
                    C7057qE0 c7057qE0 = C0853Ie2.I;
                    if (c0853Ie2.s(str, 80, c1630Pr0, this) == xu) {
                        return xu;
                    }
                }
                return ug2;
            }
            Gg3.i(obj);
            WU wu4 = (WU) this.V;
            this.V = wu4;
            this.U = 1;
            if (R03.b(2000L, this) == xu) {
                return xu;
            }
            wu = wu4;
            if (this.W.l != this.X) {
                return ug2;
            }
            List listB = this.W.b.b();
            Set set = this.X;
            if (!listB.isEmpty()) {
                Iterator it2 = listB.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                    C5286jd2 c5286jd2 = (C5286jd2) it2.next();
                    if ((!AbstractC8011tn2.o(c5286jd2.e)) && !set.contains(c5286jd2.a.toLowerCase(Locale.ROOT))) {
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            if (this.X.isEmpty() || z) {
                C0853Ie2 c0853Ie3 = this.W;
                this.V = wu;
                this.U = 2;
                obj = C0853Ie2.j(15000L, this, c0853Ie3);
                r2 = wu;
                if (obj == xu) {
                    return xu;
                }
                nu1 = (Map) obj;
                r1 = r2;
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                map = (Map) nu1;
                if (map == null) {
                    map = R50.O;
                }
                if (this.W.l == this.X) {
                    Collection collectionValues2 = map.values();
                    c0853Ie2 = this.W;
                    r5 = r1;
                    it = collectionValues2.iterator();
                    while (it.hasNext()) {
                        C5911ly1 c5911ly2 = (C5911ly1) it.next();
                        str = (String) c5911ly2.O;
                        c1630Pr0 = (C1630Pr0) c5911ly2.P;
                        this.V = r5;
                        this.S = c0853Ie2;
                        this.T = it;
                        this.U = 3;
                        C7057qE0 c7057qE1 = C0853Ie2.I;
                        if (c0853Ie2.s(str, 80, c1630Pr0, this) == xu) {
                            return xu;
                        }
                    }
                }
            }
            return ug2;
        } catch (Throwable th) {
            nu1 = new NU1(th);
            r1 = r2;
        }
    }
}
