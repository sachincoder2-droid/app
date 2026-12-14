package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.time.format.DateTimeFormatter;

/* JADX INFO: renamed from: Ok1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1499Ok1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ AbstractC6978px0 U;
    public final /* synthetic */ InterfaceC0035Ai0 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1499Ok1(Context context, AbstractC6978px0 abstractC6978px0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = abstractC6978px0;
        this.V = interfaceC0035Ai0;
        this.W = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
        this.Y = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1499Ok1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1499Ok1(this.T, this.U, this.V, this.W, this.X, this.Y, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        InterfaceC6123mk1 interfaceC6123mk1 = this.Y;
        InterfaceC6123mk1 interfaceC6123mk2 = this.W;
        try {
            if (i == 0) {
                Gg3.i(obj);
                Integer num = new Integer(R.string.toolsui_images_working);
                DateTimeFormatter dateTimeFormatter = AbstractC2331Wk1.a;
                interfaceC6123mk2.setValue(num);
                C5642ky0 c5642ky0 = C5642ky0.a;
                Context context = this.T;
                AbstractC6978px0 abstractC6978px0 = this.U;
                this.S = 1;
                obj = AbstractC5030if3.h(AbstractC5651l00.b, new C4572gy0(null, abstractC6978px0, context), this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            AbstractC2694Zx0 abstractC2694Zx0 = (AbstractC2694Zx0) obj;
            interfaceC6123mk2.setValue(new Integer(AbstractC2331Wk1.h(abstractC2694Zx0)));
            boolean z = abstractC2694Zx0 instanceof C2486Xx0;
            InterfaceC6123mk1 interfaceC6123mk3 = this.X;
            if (z) {
                interfaceC6123mk3.setValue(((C2486Xx0) abstractC2694Zx0).a);
                this.V.a();
            } else if ((abstractC2694Zx0 instanceof C1862Rx0) && ((C1862Rx0) abstractC2694Zx0).a.length() > 0) {
                interfaceC6123mk3.setValue(((C1862Rx0) abstractC2694Zx0).a);
            }
            AbstractC2331Wk1.f(interfaceC6123mk1, false);
            return UG2.a;
        } catch (Throwable th) {
            AbstractC2331Wk1.f(interfaceC6123mk1, false);
            throw th;
        }
    }
}
