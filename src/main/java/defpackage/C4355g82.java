package defpackage;

import android.content.Context;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: g82, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4355g82 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public GA0 S;
    public Map T;
    public InterfaceC6123mk1 U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ GA0 Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4355g82(Context context, GA0 ga0, boolean z, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.X = context;
        this.Y = ga0;
        this.Z = z;
        this.a0 = interfaceC6123mk1;
        this.b0 = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4355g82) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4355g82 c4355g82 = new C4355g82(this.X, this.Y, this.Z, this.a0, this.b0, interfaceC4174fU);
        c4355g82.W = obj;
        return c4355g82;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0081 A[Catch: all -> 0x0094, TryCatch #1 {all -> 0x0094, blocks: (B:13:0x002f, B:29:0x007b, B:31:0x0081, B:33:0x008f, B:32:0x0086, B:25:0x0054), top: B:46:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0086 A[Catch: all -> 0x0094, TryCatch #1 {all -> 0x0094, blocks: (B:13:0x002f, B:29:0x007b, B:31:0x0081, B:33:0x008f, B:32:0x0086, B:25:0x0054), top: B:46:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ad A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ae  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        GA0 ga0;
        Map map;
        InterfaceC6123mk1 interfaceC6123mk1;
        InterfaceC6123mk1 interfaceC6123mk2;
        Object objH;
        InterfaceC6123mk1 interfaceC6123mk3;
        Map mapSingletonMap;
        XU xu = XU.O;
        Object obj2 = this.V;
        GA0 ga1 = this.Y;
        Context context = this.X;
        try {
            try {
                try {
                    if (obj2 != 0) {
                        if (obj2 == 1) {
                            WU wu = (WU) this.W;
                            Gg3.i(obj);
                            obj2 = wu;
                        } else if (obj2 == 2) {
                            interfaceC6123mk1 = this.U;
                            map = this.T;
                            ga0 = this.S;
                            Gg3.i(obj);
                            if (map.isEmpty()) {
                                mapSingletonMap = Collections.singletonMap(ga0, obj);
                            } else {
                                LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                                linkedHashMap.put(ga0, obj);
                                mapSingletonMap = linkedHashMap;
                            }
                            float f = AbstractC5693l82.a;
                            interfaceC6123mk1.setValue(mapSingletonMap);
                            interfaceC6123mk2 = this.b0;
                            this.W = interfaceC6123mk2;
                            this.S = null;
                            this.T = null;
                            this.U = null;
                            this.V = 3;
                            objH = AbstractC5030if3.h(AbstractC5651l00.b, new V82(context, null), this);
                            if (objH == xu) {
                                return xu;
                            }
                            interfaceC6123mk3 = interfaceC6123mk2;
                            obj = objH;
                        } else {
                            if (obj2 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC6123mk3 = (InterfaceC6123mk1) this.W;
                            Gg3.i(obj);
                        }
                        float f2 = AbstractC5693l82.a;
                        interfaceC6123mk3.setValue((Map) obj);
                        return UG2.a;
                    }
                    Gg3.i(obj);
                    WU wu2 = (WU) this.W;
                    C3639dU c3639dU = P82.a;
                    boolean z = this.Z;
                    this.W = wu2;
                    this.V = 1;
                    obj2 = wu2;
                    if (P82.a(context, ga1, z, this) == xu) {
                        return xu;
                    }
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
            }
        } catch (Throwable unused3) {
        }
        InterfaceC6123mk1 interfaceC6123mk4 = this.a0;
        float f3 = AbstractC5693l82.a;
        Map map2 = (Map) interfaceC6123mk4.getValue();
        C3639dU c3639dU2 = P82.a;
        this.W = obj2;
        this.S = ga1;
        this.T = map2;
        this.U = interfaceC6123mk4;
        this.V = 2;
        Object objH2 = AbstractC5030if3.h(AbstractC5651l00.b, new L82(context, ga1, null), this);
        if (objH2 == xu) {
            return xu;
        }
        ga0 = ga1;
        map = map2;
        interfaceC6123mk1 = interfaceC6123mk4;
        obj = objH2;
        if (map.isEmpty()) {
            mapSingletonMap = Collections.singletonMap(ga0, obj);
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(map);
            linkedHashMap2.put(ga0, obj);
            mapSingletonMap = linkedHashMap2;
        }
        float f4 = AbstractC5693l82.a;
        interfaceC6123mk1.setValue(mapSingletonMap);
        interfaceC6123mk2 = this.b0;
        this.W = interfaceC6123mk2;
        this.S = null;
        this.T = null;
        this.U = null;
        this.V = 3;
        objH = AbstractC5030if3.h(AbstractC5651l00.b, new V82(context, null), this);
        if (objH == xu) {
            return xu;
        }
        interfaceC6123mk3 = interfaceC6123mk2;
        obj = objH;
        float f5 = AbstractC5693l82.a;
        interfaceC6123mk3.setValue((Map) obj);
        return UG2.a;
    }
}
