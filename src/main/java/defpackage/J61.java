package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class J61 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public EnumC8433vN1 S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ MayaForegroundService V;
    public final /* synthetic */ long W;
    public final /* synthetic */ long X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J61(MayaForegroundService mayaForegroundService, long j, long j2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = mayaForegroundService;
        this.W = j;
        this.X = j2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((J61) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        J61 j61 = new J61(this.V, this.W, this.X, interfaceC4174fU);
        j61.U = obj;
        return j61;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x014a  */
    /* JADX WARN: Code duplicated, block: B:103:0x014e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0152  */
    /* JADX WARN: Code duplicated, block: B:108:0x015a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0177  */
    /* JADX WARN: Code duplicated, block: B:113:0x0194  */
    /* JADX WARN: Code duplicated, block: B:115:0x019a  */
    /* JADX WARN: Code duplicated, block: B:151:0x00b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0051 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:10:0x002d, B:15:0x004b, B:17:0x0051, B:20:0x0059, B:22:0x005f, B:25:0x0064, B:27:0x0074, B:31:0x0083, B:33:0x008b, B:41:0x00aa, B:43:0x00b4, B:44:0x00b6, B:46:0x00be, B:53:0x00c8, B:55:0x00ce, B:66:0x00e8, B:68:0x00f4, B:81:0x010b, B:57:0x00d3, B:59:0x00d8, B:65:0x00e6, B:51:0x00c6, B:52:0x00c7, B:37:0x009d, B:145:0x0201, B:45:0x00b7), top: B:150:0x002d, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x005f A[Catch: all -> 0x0032, TRY_LEAVE, TryCatch #0 {all -> 0x0032, blocks: (B:10:0x002d, B:15:0x004b, B:17:0x0051, B:20:0x0059, B:22:0x005f, B:25:0x0064, B:27:0x0074, B:31:0x0083, B:33:0x008b, B:41:0x00aa, B:43:0x00b4, B:44:0x00b6, B:46:0x00be, B:53:0x00c8, B:55:0x00ce, B:66:0x00e8, B:68:0x00f4, B:81:0x010b, B:57:0x00d3, B:59:0x00d8, B:65:0x00e6, B:51:0x00c6, B:52:0x00c7, B:37:0x009d, B:145:0x0201, B:45:0x00b7), top: B:150:0x002d, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0064 A[Catch: all -> 0x0032, TRY_ENTER, TryCatch #0 {all -> 0x0032, blocks: (B:10:0x002d, B:15:0x004b, B:17:0x0051, B:20:0x0059, B:22:0x005f, B:25:0x0064, B:27:0x0074, B:31:0x0083, B:33:0x008b, B:41:0x00aa, B:43:0x00b4, B:44:0x00b6, B:46:0x00be, B:53:0x00c8, B:55:0x00ce, B:66:0x00e8, B:68:0x00f4, B:81:0x010b, B:57:0x00d3, B:59:0x00d8, B:65:0x00e6, B:51:0x00c6, B:52:0x00c7, B:37:0x009d, B:145:0x0201, B:45:0x00b7), top: B:150:0x002d, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0074 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:10:0x002d, B:15:0x004b, B:17:0x0051, B:20:0x0059, B:22:0x005f, B:25:0x0064, B:27:0x0074, B:31:0x0083, B:33:0x008b, B:41:0x00aa, B:43:0x00b4, B:44:0x00b6, B:46:0x00be, B:53:0x00c8, B:55:0x00ce, B:66:0x00e8, B:68:0x00f4, B:81:0x010b, B:57:0x00d3, B:59:0x00d8, B:65:0x00e6, B:51:0x00c6, B:52:0x00c7, B:37:0x009d, B:145:0x0201, B:45:0x00b7), top: B:150:0x002d, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0081  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:10:0x002d, B:15:0x004b, B:17:0x0051, B:20:0x0059, B:22:0x005f, B:25:0x0064, B:27:0x0074, B:31:0x0083, B:33:0x008b, B:41:0x00aa, B:43:0x00b4, B:44:0x00b6, B:46:0x00be, B:53:0x00c8, B:55:0x00ce, B:66:0x00e8, B:68:0x00f4, B:81:0x010b, B:57:0x00d3, B:59:0x00d8, B:65:0x00e6, B:51:0x00c6, B:52:0x00c7, B:37:0x009d, B:145:0x0201, B:45:0x00b7), top: B:150:0x002d, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x009c  */
    /* JADX WARN: Code duplicated, block: B:37:0x009d A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:10:0x002d, B:15:0x004b, B:17:0x0051, B:20:0x0059, B:22:0x005f, B:25:0x0064, B:27:0x0074, B:31:0x0083, B:33:0x008b, B:41:0x00aa, B:43:0x00b4, B:44:0x00b6, B:46:0x00be, B:53:0x00c8, B:55:0x00ce, B:66:0x00e8, B:68:0x00f4, B:81:0x010b, B:57:0x00d3, B:59:0x00d8, B:65:0x00e6, B:51:0x00c6, B:52:0x00c7, B:37:0x009d, B:145:0x0201, B:45:0x00b7), top: B:150:0x002d, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b4 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:10:0x002d, B:15:0x004b, B:17:0x0051, B:20:0x0059, B:22:0x005f, B:25:0x0064, B:27:0x0074, B:31:0x0083, B:33:0x008b, B:41:0x00aa, B:43:0x00b4, B:44:0x00b6, B:46:0x00be, B:53:0x00c8, B:55:0x00ce, B:66:0x00e8, B:68:0x00f4, B:81:0x010b, B:57:0x00d3, B:59:0x00d8, B:65:0x00e6, B:51:0x00c6, B:52:0x00c7, B:37:0x009d, B:145:0x0201, B:45:0x00b7), top: B:150:0x002d, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ce A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:10:0x002d, B:15:0x004b, B:17:0x0051, B:20:0x0059, B:22:0x005f, B:25:0x0064, B:27:0x0074, B:31:0x0083, B:33:0x008b, B:41:0x00aa, B:43:0x00b4, B:44:0x00b6, B:46:0x00be, B:53:0x00c8, B:55:0x00ce, B:66:0x00e8, B:68:0x00f4, B:81:0x010b, B:57:0x00d3, B:59:0x00d8, B:65:0x00e6, B:51:0x00c6, B:52:0x00c7, B:37:0x009d, B:145:0x0201, B:45:0x00b7), top: B:150:0x002d, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d3 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:10:0x002d, B:15:0x004b, B:17:0x0051, B:20:0x0059, B:22:0x005f, B:25:0x0064, B:27:0x0074, B:31:0x0083, B:33:0x008b, B:41:0x00aa, B:43:0x00b4, B:44:0x00b6, B:46:0x00be, B:53:0x00c8, B:55:0x00ce, B:66:0x00e8, B:68:0x00f4, B:81:0x010b, B:57:0x00d3, B:59:0x00d8, B:65:0x00e6, B:51:0x00c6, B:52:0x00c7, B:37:0x009d, B:145:0x0201, B:45:0x00b7), top: B:150:0x002d, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d8 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:10:0x002d, B:15:0x004b, B:17:0x0051, B:20:0x0059, B:22:0x005f, B:25:0x0064, B:27:0x0074, B:31:0x0083, B:33:0x008b, B:41:0x00aa, B:43:0x00b4, B:44:0x00b6, B:46:0x00be, B:53:0x00c8, B:55:0x00ce, B:66:0x00e8, B:68:0x00f4, B:81:0x010b, B:57:0x00d3, B:59:0x00d8, B:65:0x00e6, B:51:0x00c6, B:52:0x00c7, B:37:0x009d, B:145:0x0201, B:45:0x00b7), top: B:150:0x002d, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00db  */
    /* JADX WARN: Code duplicated, block: B:61:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e6 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:10:0x002d, B:15:0x004b, B:17:0x0051, B:20:0x0059, B:22:0x005f, B:25:0x0064, B:27:0x0074, B:31:0x0083, B:33:0x008b, B:41:0x00aa, B:43:0x00b4, B:44:0x00b6, B:46:0x00be, B:53:0x00c8, B:55:0x00ce, B:66:0x00e8, B:68:0x00f4, B:81:0x010b, B:57:0x00d3, B:59:0x00d8, B:65:0x00e6, B:51:0x00c6, B:52:0x00c7, B:37:0x009d, B:145:0x0201, B:45:0x00b7), top: B:150:0x002d, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x00f4 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:10:0x002d, B:15:0x004b, B:17:0x0051, B:20:0x0059, B:22:0x005f, B:25:0x0064, B:27:0x0074, B:31:0x0083, B:33:0x008b, B:41:0x00aa, B:43:0x00b4, B:44:0x00b6, B:46:0x00be, B:53:0x00c8, B:55:0x00ce, B:66:0x00e8, B:68:0x00f4, B:81:0x010b, B:57:0x00d3, B:59:0x00d8, B:65:0x00e6, B:51:0x00c6, B:52:0x00c7, B:37:0x009d, B:145:0x0201, B:45:0x00b7), top: B:150:0x002d, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0105  */
    /* JADX WARN: Code duplicated, block: B:79:0x0108 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x010a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0119 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x011e  */
    /* JADX WARN: Code duplicated, block: B:87:0x012d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0130 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0134  */
    /* JADX WARN: Code duplicated, block: B:92:0x0137  */
    /* JADX WARN: Code duplicated, block: B:94:0x0139  */
    /* JADX WARN: Code duplicated, block: B:95:0x013c  */
    /* JADX WARN: Code duplicated, block: B:96:0x013f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0146  */
    /* JADX WARN: Path cross not found for [B:43:0x00b4, B:49:0x00c3], limit reached: 149 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x0117 -> B:84:0x011a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 525
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.J61.u(java.lang.Object):java.lang.Object");
    }
}
