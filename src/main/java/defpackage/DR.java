package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class DR extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Object S;
    public InterfaceC6123mk1 T;
    public InterfaceC0035Ai0 U;
    public InterfaceC6123mk1 V;
    public InterfaceC6123mk1 W;
    public int X;
    public final /* synthetic */ C8179uR Y;
    public final /* synthetic */ C8715wR Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ Context c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;
    public final /* synthetic */ InterfaceC0035Ai0 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DR(C8179uR c8179uR, C8715wR c8715wR, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.Y = c8179uR;
        this.Z = c8715wR;
        this.a0 = interfaceC6123mk1;
        this.b0 = interfaceC6123mk2;
        this.c0 = context;
        this.d0 = interfaceC6123mk3;
        this.e0 = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((DR) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new DR(this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009f  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c3  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object objC;
        Object objB;
        Object obj2;
        InterfaceC0035Ai0 interfaceC0035Ai0;
        InterfaceC6123mk1 interfaceC6123mk1;
        InterfaceC6123mk1 interfaceC6123mk2;
        InterfaceC6123mk1 interfaceC6123mk3;
        Throwable thA;
        Throwable thA2;
        XU xu = XU.O;
        int i = this.X;
        C8715wR c8715wR = this.Z;
        C8179uR c8179uR = this.Y;
        InterfaceC6123mk1 interfaceC6123mk4 = this.b0;
        InterfaceC6123mk1 interfaceC6123mk5 = this.a0;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
                objC = ((OU1) obj).O;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC6123mk1 = this.W;
                interfaceC6123mk2 = this.V;
                interfaceC0035Ai0 = this.U;
                interfaceC6123mk3 = this.T;
                obj2 = this.S;
                Gg3.i(obj);
                objB = ((OU1) obj).O;
            }
            if (!(objB instanceof NU1)) {
                AbstractC5312ji3.l(interfaceC6123mk2, false);
                interfaceC0035Ai0.a();
            }
            thA2 = OU1.a(objB);
            if (thA2 != null) {
                AbstractC5312ji3.l(interfaceC6123mk2, false);
                interfaceC6123mk3.setValue(null);
                interfaceC6123mk1.setValue(thA2.getMessage());
            }
            objC = obj2;
            thA = OU1.a(objC);
            if (thA != null) {
                AbstractC5312ji3.l(interfaceC6123mk5, false);
                interfaceC6123mk4.setValue(thA.getMessage());
            }
            return UG2.a;
        }
        Gg3.i(obj);
        AbstractC5312ji3.l(interfaceC6123mk5, true);
        interfaceC6123mk4.setValue(null);
        this.X = 1;
        objC = c8179uR.c(c8715wR, this);
        if (objC == xu) {
            return xu;
        }
        if (!(objC instanceof NU1)) {
            C4698hR c4698hR = (C4698hR) objC;
            InterfaceC6123mk1 interfaceC6123mk6 = this.d0;
            interfaceC6123mk6.setValue(c4698hR);
            String str = c4698hR.b;
            Context context = this.c0;
            Object systemService = context.getSystemService("clipboard");
            ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
            if (clipboardManager != null) {
                clipboardManager.setPrimaryClip(ClipData.newPlainText("Maya connector code", str));
            }
            AbstractC3702dh3.b(context, c4698hR.c);
            this.S = objC;
            this.T = interfaceC6123mk6;
            InterfaceC0035Ai0 interfaceC0035Ai1 = this.e0;
            this.U = interfaceC0035Ai1;
            this.V = interfaceC6123mk5;
            this.W = interfaceC6123mk4;
            this.X = 2;
            objB = c8179uR.b(c8715wR, c4698hR, this);
            if (objB == xu) {
                return xu;
            }
            obj2 = objC;
            interfaceC0035Ai0 = interfaceC0035Ai1;
            interfaceC6123mk1 = interfaceC6123mk4;
            interfaceC6123mk2 = interfaceC6123mk5;
            interfaceC6123mk3 = interfaceC6123mk6;
            if (!(objB instanceof NU1)) {
                AbstractC5312ji3.l(interfaceC6123mk2, false);
                interfaceC0035Ai0.a();
            }
            thA2 = OU1.a(objB);
            if (thA2 != null) {
                AbstractC5312ji3.l(interfaceC6123mk2, false);
                interfaceC6123mk3.setValue(null);
                interfaceC6123mk1.setValue(thA2.getMessage());
            }
            objC = obj2;
        }
        thA = OU1.a(objC);
        if (thA != null) {
            AbstractC5312ji3.l(interfaceC6123mk5, false);
            interfaceC6123mk4.setValue(thA.getMessage());
        }
        return UG2.a;
    }
}
