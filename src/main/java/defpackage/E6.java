package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class E6 {
    public boolean c;
    public int e;
    public TJ1 f;
    public boolean h;
    public int i;
    public String j;
    public C5410k52 k;
    public final C4368gB1 a = new C4368gB1();
    public final ArrayDeque b = new ArrayDeque();
    public final C2053Tt d = Og3.a(-1, 0, 6);
    public final ArrayList g = new ArrayList();

    public final void a() {
        synchronized (this) {
            this.e++;
            this.g.clear();
        }
    }

    public final void b() {
        synchronized (this) {
            Iterator it = this.a.b().iterator();
            while (it.hasNext()) {
                this.b.add(new C6((String) it.next(), this.e));
            }
        }
        this.d.s(UG2.a);
    }

    public final void c(String str) {
        synchronized (this) {
            ((StringBuilder) this.a.d).append(str);
        }
        this.d.s(UG2.a);
    }

    public final void d() {
        synchronized (this) {
            try {
                this.b.clear();
                ((StringBuilder) this.a.d).setLength(0);
                C5410k52 c5410k52 = this.k;
                if (c5410k52 != null) {
                    c5410k52.g();
                }
                this.k = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x00e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x00d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x011a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0055 A[Catch: all -> 0x00af, TryCatch #4 {all -> 0x00af, blocks: (B:22:0x004a, B:24:0x0055, B:35:0x0091, B:44:0x00ac, B:39:0x009e, B:41:0x00a6, B:48:0x00b4, B:50:0x00b8, B:52:0x00bc, B:54:0x00c1, B:56:0x00ca, B:53:0x00bf, B:26:0x0059, B:29:0x0063, B:32:0x008a), top: B:109:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0059 A[Catch: all -> 0x00af, TryCatch #4 {all -> 0x00af, blocks: (B:22:0x004a, B:24:0x0055, B:35:0x0091, B:44:0x00ac, B:39:0x009e, B:41:0x00a6, B:48:0x00b4, B:50:0x00b8, B:52:0x00bc, B:54:0x00c1, B:56:0x00ca, B:53:0x00bf, B:26:0x0059, B:29:0x0063, B:32:0x008a), top: B:109:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0061  */
    /* JADX WARN: Code duplicated, block: B:29:0x0063 A[Catch: all -> 0x00af, TryCatch #4 {all -> 0x00af, blocks: (B:22:0x004a, B:24:0x0055, B:35:0x0091, B:44:0x00ac, B:39:0x009e, B:41:0x00a6, B:48:0x00b4, B:50:0x00b8, B:52:0x00bc, B:54:0x00c1, B:56:0x00ca, B:53:0x00bf, B:26:0x0059, B:29:0x0063, B:32:0x008a), top: B:109:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0088  */
    /* JADX WARN: Code duplicated, block: B:32:0x008a A[Catch: all -> 0x00af, TryCatch #4 {all -> 0x00af, blocks: (B:22:0x004a, B:24:0x0055, B:35:0x0091, B:44:0x00ac, B:39:0x009e, B:41:0x00a6, B:48:0x00b4, B:50:0x00b8, B:52:0x00bc, B:54:0x00c1, B:56:0x00ca, B:53:0x00bf, B:26:0x0059, B:29:0x0063, B:32:0x008a), top: B:109:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0091 A[Catch: all -> 0x00af, TryCatch #4 {all -> 0x00af, blocks: (B:22:0x004a, B:24:0x0055, B:35:0x0091, B:44:0x00ac, B:39:0x009e, B:41:0x00a6, B:48:0x00b4, B:50:0x00b8, B:52:0x00bc, B:54:0x00c1, B:56:0x00ca, B:53:0x00bf, B:26:0x0059, B:29:0x0063, B:32:0x008a), top: B:109:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0099  */
    /* JADX WARN: Code duplicated, block: B:38:0x009b  */
    /* JADX WARN: Code duplicated, block: B:39:0x009e A[Catch: all -> 0x00af, TryCatch #4 {all -> 0x00af, blocks: (B:22:0x004a, B:24:0x0055, B:35:0x0091, B:44:0x00ac, B:39:0x009e, B:41:0x00a6, B:48:0x00b4, B:50:0x00b8, B:52:0x00bc, B:54:0x00c1, B:56:0x00ca, B:53:0x00bf, B:26:0x0059, B:29:0x0063, B:32:0x008a), top: B:109:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6 A[Catch: all -> 0x00af, TryCatch #4 {all -> 0x00af, blocks: (B:22:0x004a, B:24:0x0055, B:35:0x0091, B:44:0x00ac, B:39:0x009e, B:41:0x00a6, B:48:0x00b4, B:50:0x00b8, B:52:0x00bc, B:54:0x00c1, B:56:0x00ca, B:53:0x00bf, B:26:0x0059, B:29:0x0063, B:32:0x008a), top: B:109:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b4 A[Catch: all -> 0x00af, TryCatch #4 {all -> 0x00af, blocks: (B:22:0x004a, B:24:0x0055, B:35:0x0091, B:44:0x00ac, B:39:0x009e, B:41:0x00a6, B:48:0x00b4, B:50:0x00b8, B:52:0x00bc, B:54:0x00c1, B:56:0x00ca, B:53:0x00bf, B:26:0x0059, B:29:0x0063, B:32:0x008a), top: B:109:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00b8 A[Catch: all -> 0x00af, TryCatch #4 {all -> 0x00af, blocks: (B:22:0x004a, B:24:0x0055, B:35:0x0091, B:44:0x00ac, B:39:0x009e, B:41:0x00a6, B:48:0x00b4, B:50:0x00b8, B:52:0x00bc, B:54:0x00c1, B:56:0x00ca, B:53:0x00bf, B:26:0x0059, B:29:0x0063, B:32:0x008a), top: B:109:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00bc A[Catch: all -> 0x00af, TryCatch #4 {all -> 0x00af, blocks: (B:22:0x004a, B:24:0x0055, B:35:0x0091, B:44:0x00ac, B:39:0x009e, B:41:0x00a6, B:48:0x00b4, B:50:0x00b8, B:52:0x00bc, B:54:0x00c1, B:56:0x00ca, B:53:0x00bf, B:26:0x0059, B:29:0x0063, B:32:0x008a), top: B:109:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00bf A[Catch: all -> 0x00af, TryCatch #4 {all -> 0x00af, blocks: (B:22:0x004a, B:24:0x0055, B:35:0x0091, B:44:0x00ac, B:39:0x009e, B:41:0x00a6, B:48:0x00b4, B:50:0x00b8, B:52:0x00bc, B:54:0x00c1, B:56:0x00ca, B:53:0x00bf, B:26:0x0059, B:29:0x0063, B:32:0x008a), top: B:109:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ca A[Catch: all -> 0x00af, TRY_LEAVE, TryCatch #4 {all -> 0x00af, blocks: (B:22:0x004a, B:24:0x0055, B:35:0x0091, B:44:0x00ac, B:39:0x009e, B:41:0x00a6, B:48:0x00b4, B:50:0x00b8, B:52:0x00bc, B:54:0x00c1, B:56:0x00ca, B:53:0x00bf, B:26:0x0059, B:29:0x0063, B:32:0x008a), top: B:109:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00eb A[Catch: all -> 0x00ee, TryCatch #2 {all -> 0x00ee, blocks: (B:66:0x00e7, B:68:0x00eb, B:71:0x00f0, B:73:0x00f6), top: B:105:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f6 A[Catch: all -> 0x00ee, TRY_LEAVE, TryCatch #2 {all -> 0x00ee, blocks: (B:66:0x00e7, B:68:0x00eb, B:71:0x00f0, B:73:0x00f6), top: B:105:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:93:0x0118 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x011d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x00f9 -> B:21:0x0049). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:56:0x00ca
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(defpackage.C7025q7 r13, defpackage.InterfaceC4174fU r14) {
        /*
            Method dump skipped, instruction units count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.E6.e(q7, fU):java.lang.Object");
    }
}
