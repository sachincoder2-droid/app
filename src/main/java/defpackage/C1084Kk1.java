package defpackage;

import android.content.Context;
import java.time.format.DateTimeFormatter;

/* JADX INFO: renamed from: Kk1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1084Kk1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1084Kk1(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context) {
        super(2, interfaceC4174fU);
        this.V = context;
        this.W = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1084Kk1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1084Kk1 c1084Kk1 = new C1084Kk1(interfaceC4174fU, this.W, this.X, this.V);
        c1084Kk1.U = obj;
        return c1084Kk1;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0084  */
    /* JADX WARN: Code duplicated, block: B:32:0x009f A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2, types: [mk1] */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        ?? r1;
        Object obj2;
        InterfaceC6123mk1 interfaceC6123mk1;
        XU xu = XU.O;
        ?? r2 = this.T;
        InterfaceC6123mk1 interfaceC6123mk2 = this.W;
        Context context = this.V;
        try {
            if (r2 != 0) {
                if (r2 == 1) {
                    interfaceC6123mk1 = this.S;
                    Gg3.i(obj);
                } else if (r2 == 2) {
                    InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) this.U;
                    Gg3.i(obj);
                    r2 = interfaceC6123mk3;
                    nu1 = (AbstractC4304fy0) obj;
                    r1 = r2;
                    obj2 = C4036ey0.a;
                    if (nu1 instanceof NU1) {
                        nu1 = obj2;
                    }
                    DateTimeFormatter dateTimeFormatter = AbstractC2331Wk1.a;
                    r1.setValue((AbstractC4304fy0) nu1);
                    ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                    C0980Jk1 c0980Jk1 = new C0980Jk1(context, null);
                    this.U = interfaceC6123mk2;
                    this.S = null;
                    this.T = 3;
                    obj = AbstractC5030if3.h(executorC8203uX, c0980Jk1, this);
                    if (obj == xu) {
                        return xu;
                    }
                } else {
                    if (r2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC6123mk2 = (InterfaceC6123mk1) this.U;
                    Gg3.i(obj);
                }
                DateTimeFormatter dateTimeFormatter2 = AbstractC2331Wk1.a;
                interfaceC6123mk2.setValue((C8853wx0) obj);
                return UG2.a;
            }
            Gg3.i(obj);
            WU wu = (WU) this.U;
            ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
            C0876Ik1 c0876Ik1 = new C0876Ik1(context, null);
            this.U = wu;
            this.S = interfaceC6123mk2;
            this.T = 1;
            obj = AbstractC5030if3.h(executorC8203uX2, c0876Ik1, this);
            if (obj == xu) {
                return xu;
            }
            interfaceC6123mk1 = interfaceC6123mk2;
            DateTimeFormatter dateTimeFormatter3 = AbstractC2331Wk1.a;
            interfaceC6123mk1.setValue((C8853wx0) obj);
            InterfaceC6123mk1 interfaceC6123mk4 = this.X;
            C5642ky0 c5642ky0 = C5642ky0.a;
            this.U = interfaceC6123mk4;
            this.S = null;
            this.T = 2;
            obj = AbstractC5030if3.h(AbstractC5651l00.b, new C5106iy0(context, null), this);
            r2 = interfaceC6123mk4;
            if (obj == xu) {
                return xu;
            }
            nu1 = (AbstractC4304fy0) obj;
            r1 = r2;
        } catch (Throwable th) {
            nu1 = new NU1(th);
            r1 = r2;
        }
        obj2 = C4036ey0.a;
        if (nu1 instanceof NU1) {
            nu1 = obj2;
        }
        DateTimeFormatter dateTimeFormatter4 = AbstractC2331Wk1.a;
        r1.setValue((AbstractC4304fy0) nu1);
        ExecutorC8203uX executorC8203uX3 = AbstractC5651l00.b;
        C0980Jk1 c0980Jk2 = new C0980Jk1(context, null);
        this.U = interfaceC6123mk2;
        this.S = null;
        this.T = 3;
        obj = AbstractC5030if3.h(executorC8203uX3, c0980Jk2, this);
        if (obj == xu) {
            return xu;
        }
        DateTimeFormatter dateTimeFormatter5 = AbstractC2331Wk1.a;
        interfaceC6123mk2.setValue((C8853wx0) obj);
        return UG2.a;
    }
}
