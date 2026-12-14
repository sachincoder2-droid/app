package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: zl2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9611zl2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public List S;
    public Iterator T;
    public int U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9611zl2(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9611zl2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9611zl2(this.V, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008f A[Catch: all -> 0x001c, CancellationException -> 0x001f, TryCatch #3 {CancellationException -> 0x001f, all -> 0x001c, blocks: (B:7:0x0017, B:16:0x002e, B:33:0x0088, B:35:0x008f, B:37:0x009d, B:43:0x00be, B:17:0x0032, B:23:0x0044, B:25:0x004c, B:28:0x0054, B:29:0x0067, B:31:0x006d, B:32:0x007b, B:20:0x0039), top: B:57:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:37:0x009d A[Catch: all -> 0x001c, CancellationException -> 0x001f, TryCatch #3 {CancellationException -> 0x001f, all -> 0x001c, blocks: (B:7:0x0017, B:16:0x002e, B:33:0x0088, B:35:0x008f, B:37:0x009d, B:43:0x00be, B:17:0x0032, B:23:0x0044, B:25:0x004c, B:28:0x0054, B:29:0x0067, B:31:0x006d, B:32:0x007b, B:20:0x0039), top: B:57:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ea A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00be A[SYNTHETIC] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        List list;
        Iterator it;
        InterfaceC4174fU interfaceC4174fU;
        C3211bs1 c3211bs1F;
        ArrayList arrayListF;
        C3557d92 c3557d92;
        K52 k52;
        List list2;
        C0673Gl2 c0673Gl2;
        Object objH;
        int i = 4;
        XU xu = XU.O;
        int i2 = this.U;
        UG2 ug2 = UG2.a;
        Context context = this.V;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    Gg3.i(obj);
                } else {
                    if (i2 == 2) {
                        it = this.T;
                        list = this.S;
                        Gg3.i(obj);
                        do {
                            interfaceC4174fU = null;
                            if (it.hasNext()) {
                                list2 = (List) it.next();
                                c0673Gl2 = C0673Gl2.a;
                                if (C0673Gl2.c(context)) {
                                    C3211bs1 c3211bs1F2 = c0673Gl2.f(context);
                                    C4923iG0 c4923iG0 = new C4923iG0(list2, interfaceC4174fU, i);
                                    this.S = list;
                                    this.T = it;
                                    this.U = 2;
                                    objH = AbstractC5030if3.h(c3211bs1F2.k, new C2359Wr1(c3211bs1F2, c4923iG0, null), this);
                                    if (objH == xu) {
                                        objH = ug2;
                                    }
                                }
                            }
                            c3211bs1F = C0673Gl2.a.f(context);
                            arrayListF = AbstractC6128ml2.f(list);
                            c3557d92 = new C3557d92(context, 8);
                            k52 = K52.r0;
                            this.S = null;
                            this.T = null;
                            this.U = 3;
                            if (AbstractC5030if3.h(c3211bs1F.k, new C2151Ur1(c3211bs1F, arrayListF, c3557d92, 8000L, k52, null), this) == xu) {
                                return xu;
                            }
                        } while (objH != xu);
                        return xu;
                    }
                    try {
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Gg3.i(obj);
                    } catch (Throwable th) {
                        C0673Gl2.d.set(false);
                        throw th;
                    }
                }
                C0673Gl2.d.set(false);
                return ug2;
            }
            Gg3.i(obj);
            this.U = 1;
            if (R03.b(8000L, this) == xu) {
                return xu;
            }
            if (C0673Gl2.a.g(context) && C0673Gl2.c(context)) {
                List listB = C0673Gl2.b(context);
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listB, 10));
                Iterator it2 = listB.iterator();
                while (it2.hasNext()) {
                    arrayList.add(AbstractC6128ml2.c((String) it2.next()));
                }
                list = listB;
                it = AbstractC6552oM.u0(arrayList, 4, 4, true).iterator();
                do {
                    interfaceC4174fU = null;
                    if (it.hasNext()) {
                        list2 = (List) it.next();
                        c0673Gl2 = C0673Gl2.a;
                        if (C0673Gl2.c(context)) {
                            C3211bs1 c3211bs1F3 = c0673Gl2.f(context);
                            C4923iG0 c4923iG1 = new C4923iG0(list2, interfaceC4174fU, i);
                            this.S = list;
                            this.T = it;
                            this.U = 2;
                            objH = AbstractC5030if3.h(c3211bs1F3.k, new C2359Wr1(c3211bs1F3, c4923iG1, null), this);
                            if (objH == xu) {
                                objH = ug2;
                            }
                        }
                    }
                    c3211bs1F = C0673Gl2.a.f(context);
                    arrayListF = AbstractC6128ml2.f(list);
                    c3557d92 = new C3557d92(context, 8);
                    k52 = K52.r0;
                    this.S = null;
                    this.T = null;
                    this.U = 3;
                    if (AbstractC5030if3.h(c3211bs1F.k, new C2151Ur1(c3211bs1F, arrayListF, c3557d92, 8000L, k52, null), this) == xu) {
                        return xu;
                    }
                    C0673Gl2.d.set(false);
                    return ug2;
                } while (objH != xu);
                return xu;
            }
            C0673Gl2.d.set(false);
            return ug2;
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th2) {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("TTS hunter-ondevice premake threw " + th2.getClass().getSimpleName());
        }
    }
}
