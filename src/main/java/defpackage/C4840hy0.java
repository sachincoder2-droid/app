package defpackage;

import android.content.Context;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: hy0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4840hy0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ Context W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4840hy0(InterfaceC4174fU interfaceC4174fU, Context context, boolean z) {
        super(2, interfaceC4174fU);
        this.V = z;
        this.W = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4840hy0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4840hy0 c4840hy0 = new C4840hy0(interfaceC4174fU, this.W, this.V);
        c4840hy0.U = obj;
        return c4840hy0;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ba  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00cc -> B:7:0x001a). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int i;
        Object nu1;
        long[] jArr;
        boolean z;
        long[] jArr2;
        int i2;
        Object objH;
        XU xu = XU.O;
        int i3 = this.T;
        UG2 ug2 = UG2.a;
        Context context = this.W;
        if (i3 == 0) {
            Gg3.i(obj);
            C0432Ed1 c0432Ed1 = C8648wA0.a;
            if (!C8648wA0.a()) {
                return ug2;
            }
            i = 0;
            try {
                List list = AbstractC9121xx0.i(context).b;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        if (!AbstractC9121xx0.a.contains(((C7513rx0) it.next()).a)) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                }
                nu1 = Boolean.valueOf(z);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj2 = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj2;
            }
            if (!((Boolean) nu1).booleanValue()) {
                return ug2;
            }
            jArr = this.V ? C5642ky0.e : new long[0];
            C5642ky0 c5642ky0 = C5642ky0.a;
            this.U = jArr;
            this.S = i;
            this.T = 1;
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new C5106iy0(context, null), this);
            if (objH == xu) {
                return xu;
            }
            long[] jArr3 = jArr;
            i2 = i;
            obj = objH;
            jArr2 = jArr3;
            if (AbstractC2894ag3.b((AbstractC4304fy0) obj, C3233by0.a)) {
            }
            return ug2;
        }
        if (i3 == 1) {
            i2 = this.S;
            jArr2 = (long[]) this.U;
            Gg3.i(obj);
            if (AbstractC2894ag3.b((AbstractC4304fy0) obj, C3233by0.a) || i2 >= jArr2.length) {
                return ug2;
            }
            i = i2 + 1;
            long j = jArr2[i2];
            this.U = jArr2;
            this.S = i;
            this.T = 2;
            if (R03.b(j, this) == xu) {
                return xu;
            }
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = this.S;
            jArr2 = (long[]) this.U;
            Gg3.i(obj);
            i = i4;
        }
        jArr = jArr2;
        C5642ky0 c5642ky1 = C5642ky0.a;
        this.U = jArr;
        this.S = i;
        this.T = 1;
        objH = AbstractC5030if3.h(AbstractC5651l00.b, new C5106iy0(context, null), this);
        if (objH == xu) {
            return xu;
        }
        long[] jArr4 = jArr;
        i2 = i;
        obj = objH;
        jArr2 = jArr4;
        if (AbstractC2894ag3.b((AbstractC4304fy0) obj, C3233by0.a)) {
        }
        return ug2;
    }
}
