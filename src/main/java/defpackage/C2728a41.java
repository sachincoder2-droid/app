package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.ArrayList;

/* JADX INFO: renamed from: a41, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2728a41 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public ArrayList S;
    public int T;
    public final /* synthetic */ MayaForegroundService U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2728a41(InterfaceC4174fU interfaceC4174fU, MayaForegroundService mayaForegroundService, String str) {
        super(2, interfaceC4174fU);
        this.U = mayaForegroundService;
        this.V = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2728a41) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2728a41(interfaceC4174fU, this.U, this.V);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b5 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:6:0x0012, B:26:0x00af, B:28:0x00b5, B:29:0x00c4, B:31:0x00c8, B:13:0x0024, B:23:0x0094, B:20:0x007d), top: B:36:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00c4 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:6:0x0012, B:26:0x00af, B:28:0x00b5, B:29:0x00c4, B:31:0x00c8, B:13:0x0024, B:23:0x0094, B:20:0x007d), top: B:36:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c8 A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:6:0x0012, B:26:0x00af, B:28:0x00b5, B:29:0x00c4, B:31:0x00c8, B:13:0x0024, B:23:0x0094, B:20:0x007d), top: B:36:0x000c }] */
    /* JADX WARN: Instruction removed from duplicated block: B:31:0x00c8, please report this as an issue */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        ArrayList arrayList;
        AbstractC2402Xc0 abstractC2402Xc0;
        XU xu = XU.O;
        int i = this.T;
        String str = this.V;
        MayaForegroundService mayaForegroundService = this.U;
        try {
            if (i != 0) {
                if (i == 1) {
                    arrayList = this.S;
                    Gg3.i(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                abstractC2402Xc0 = (AbstractC2402Xc0) obj;
                if (abstractC2402Xc0 instanceof C2298Wc0) {
                    C3307cE c3307cE = new C3307cE(((C2298Wc0) abstractC2402Xc0).a, true, false);
                    GD0 gd0 = MayaForegroundService.T5;
                    mayaForegroundService.X2(c3307cE);
                } else if (abstractC2402Xc0 instanceof C2194Vc0) {
                    C3307cE c3307cE2 = new C3307cE("[chat] " + ((C2194Vc0) abstractC2402Xc0).a, true, false);
                    GD0 gd1 = MayaForegroundService.T5;
                    mayaForegroundService.X2(c3307cE2);
                }
                C2544Yl2 c2544Yl2 = MayaForegroundService.t6;
                Boolean bool = Boolean.FALSE;
                c2544Yl2.getClass();
                c2544Yl2.j(null, bool);
                return UG2.a;
            }
            Gg3.i(obj);
            Iterable<C3040bE> iterable = (Iterable) C2772aE.k.i(mayaForegroundService.getApplicationContext()).f.O.getValue();
            arrayList = new ArrayList(AbstractC7088qM.r(iterable, 10));
            for (C3040bE c3040bE : iterable) {
                arrayList.add(new C5911ly1(Boolean.valueOf(c3040bE.a), c3040bE.b));
            }
            mayaForegroundService.X2(new C3307cE(str, false, false));
            C2544Yl2 c2544Yl3 = MayaForegroundService.t6;
            Boolean bool2 = Boolean.TRUE;
            c2544Yl3.getClass();
            c2544Yl3.j(null, bool2);
            S72 s72D = S72.g.d(mayaForegroundService.getApplicationContext());
            this.S = arrayList;
            this.T = 1;
            obj = AbstractC7301r83.d(s72D.f, this);
            if (obj == xu) {
                return xu;
            }
            C3679dd0 c3679dd0 = new C3679dd0(((C4205fb1) obj).a);
            this.S = null;
            this.T = 2;
            obj = AbstractC5030if3.h(AbstractC5651l00.b, new C2610Zc0(c3679dd0, arrayList, str, null), this);
            if (obj == xu) {
                return xu;
            }
            abstractC2402Xc0 = (AbstractC2402Xc0) obj;
            if (abstractC2402Xc0 instanceof C2298Wc0) {
                C3307cE c3307cE3 = new C3307cE(((C2298Wc0) abstractC2402Xc0).a, true, false);
                GD0 gd2 = MayaForegroundService.T5;
                mayaForegroundService.X2(c3307cE3);
            } else if (abstractC2402Xc0 instanceof C2194Vc0) {
                C3307cE c3307cE4 = new C3307cE("[chat] " + ((C2194Vc0) abstractC2402Xc0).a, true, false);
                GD0 gd3 = MayaForegroundService.T5;
                mayaForegroundService.X2(c3307cE4);
            }
            C2544Yl2 c2544Yl4 = MayaForegroundService.t6;
            Boolean bool3 = Boolean.FALSE;
            c2544Yl4.getClass();
            c2544Yl4.j(null, bool3);
            return UG2.a;
        } catch (Throwable th) {
            C2544Yl2 c2544Yl5 = MayaForegroundService.t6;
            Boolean bool4 = Boolean.FALSE;
            c2544Yl5.getClass();
            c2544Yl5.j(null, bool4);
            throw th;
        }
    }
}
