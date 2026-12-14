package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class M71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C5766lQ1 S;
    public MayaForegroundService T;
    public C2837aU0 U;
    public Map V;
    public Iterator W;
    public C4175fU0 X;
    public Object Y;
    public JSONObject Z;
    public int a0;
    public int b0;
    public int c0;
    public boolean d0;
    public int e0;
    public /* synthetic */ Object f0;
    public final /* synthetic */ C2837aU0 g0;
    public final /* synthetic */ MayaForegroundService h0;
    public final /* synthetic */ Map i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M71(C2837aU0 c2837aU0, MayaForegroundService mayaForegroundService, LinkedHashMap linkedHashMap, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.g0 = c2837aU0;
        this.h0 = mayaForegroundService;
        this.i0 = linkedHashMap;
    }

    public static final void x(C5766lQ1 c5766lQ1, int i, int i2) {
        Iterable<E5> iterable = (Iterable) c5766lQ1.O;
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(iterable, 10));
        for (E5 e5A : iterable) {
            if (e5A.a == i) {
                e5A = E5.a(e5A, 0, i2, 3);
            }
            arrayList.add(e5A);
        }
        c5766lQ1.O = arrayList;
    }

    public static final void y(C2837aU0 c2837aU0, C5766lQ1 c5766lQ1, int i, String str) {
        C2544Yl2 c2544Yl2 = MayaForegroundService.T6;
        C3004b6 c3004b6 = new C3004b6(i, 48, AbstractC1329Mu.h("▶️ ", c2837aU0.b), str, (List) c5766lQ1.O);
        c2544Yl2.getClass();
        c2544Yl2.j(null, c3004b6);
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((M71) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        M71 m71 = new M71(this.g0, this.h0, (LinkedHashMap) this.i0, interfaceC4174fU);
        m71.f0 = obj;
        return m71;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:128:0x0407 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:131:0x0455 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:132:0x0456  */
    /* JADX WARN: Code duplicated, block: B:197:0x02c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0181  */
    /* JADX WARN: Code duplicated, block: B:34:0x0189  */
    /* JADX WARN: Code duplicated, block: B:36:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:37:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:40:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:42:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:47:0x0230 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x0231  */
    /* JADX WARN: Code duplicated, block: B:51:0x0243  */
    /* JADX WARN: Code duplicated, block: B:53:0x0246  */
    /* JADX WARN: Code duplicated, block: B:55:0x028e  */
    /* JADX WARN: Code duplicated, block: B:60:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x02ca A[Catch: Exception -> 0x031e, TRY_LEAVE, TryCatch #3 {Exception -> 0x031e, blocks: (B:61:0x02c6, B:63:0x02ca), top: B:197:0x02c6 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x02fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:88:0x0327  */
    /* JADX WARN: Code duplicated, block: B:93:0x0348 A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:141:0x04bb -> B:142:0x04bd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 1480
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.M71.u(java.lang.Object):java.lang.Object");
    }
}
