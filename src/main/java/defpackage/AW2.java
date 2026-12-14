package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.hardware.camera2.CameraDevice;
import android.net.Uri;
import android.provider.DocumentsContract;
import androidx.work.impl.WorkDatabase;
import com.google.crypto.tink.subtle.Base64;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class AW2 implements T20, InterfaceC1906Si0 {
    public final /* synthetic */ int O;
    public Object P;
    public Object Q;

    public /* synthetic */ AW2(int i, Object obj, Object obj2) {
        this.O = i;
        this.Q = obj;
        this.P = obj2;
    }

    public static C3479cs2 c(C3479cs2 c3479cs2) {
        long j = c3479cs2.a;
        long j2 = c3479cs2.b;
        long j3 = AbstractC9316yf3.j(j - j2, 0L, 10800000L);
        if (j2 <= 0 || j3 < 60000) {
            return c3479cs2;
        }
        int i = c3479cs2.e;
        if (i != 0) {
            long j4 = c3479cs2.d;
            if (j4 > 0) {
                j3 = ((j4 * ((long) 3)) + j3) / ((long) 4);
            }
        }
        return C3479cs2.a(c3479cs2, 0L, j3, i + 1, 7);
    }

    public static AW2 h(C6129mm c6129mm) {
        C1293Ml c1293Ml = C1293Ml.c;
        Re3.e(c6129mm, "quality cannot be null");
        Re3.e(c1293Ml, "fallbackStrategy cannot be null");
        Re3.b("Invalid quality: " + c6129mm, C6129mm.j.contains(c6129mm));
        return new AW2(Collections.singletonList(c6129mm), c1293Ml);
    }

    public static AW2 i(List list, C1293Ml c1293Ml) {
        Re3.e(list, "qualities cannot be null");
        Re3.b("qualities cannot be empty", !list.isEmpty());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C6129mm c6129mm = (C6129mm) it.next();
            Re3.b("qualities contain invalid quality: " + c6129mm, C6129mm.j.contains(c6129mm));
        }
        return new AW2(list, c1293Ml);
    }

    private final void o(Throwable th) {
    }

    public static ArrayList t(String str) {
        List listD0 = AbstractC5868ln2.d0(AbstractC5868ln2.s0(str).toString(), new char[]{' ', '\n', '\t'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // defpackage.T20
    public Object a(P20 p20, InterfaceC4174fU interfaceC4174fU) {
        Object objA = ((C9274yW2) this.Q).a(EnumC8802wk1.P, new E9(this, p20, null), interfaceC4174fU);
        return objA == XU.O ? objA : UG2.a;
    }

    public synchronized void b(C6950pq0 c6950pq0, long j) {
        try {
            f(j);
            ArrayList<C6146mq0> arrayList = (ArrayList) this.Q;
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                for (C6146mq0 c6146mq0 : arrayList) {
                    if (AbstractC2894ag3.b(c6146mq0.a, c6950pq0.a()) && j - c6146mq0.b < 5000) {
                        return;
                    }
                }
            }
            ((ArrayList) this.Q).add(new C6146mq0(j, c6950pq0.a()));
            while (((ArrayList) this.Q).size() > 16) {
                ((ArrayList) this.Q).remove(0);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public C3479cs2 d() {
        C3479cs2 c3479cs2 = (C3479cs2) this.Q;
        if (c3479cs2 != null) {
            return c3479cs2;
        }
        NY ny = (NY) this.P;
        C3479cs2 c3479cs3 = new C3479cs2(ny.B().getInt("conversations", 0), ny.B().getLong("last_line_ms", 0L), ny.B().getLong("conversation_start_ms", 0L), ny.B().getLong("gap_before_ms", -1L), ny.B().getLong("usual_ms", 0L));
        this.Q = c3479cs3;
        return c3479cs3;
    }

    @Override // defpackage.InterfaceC1906Si0
    public void e(Object obj) {
        CameraDevice cameraDevice;
        switch (this.O) {
            case 2:
                JA0 ja0 = (JA0) obj;
                C0142Bj c0142Bj = (C0142Bj) this.Q;
                if (!c0142Bj.i || c0142Bj.l != ((C7288r60) this.P)) {
                    ja0.a();
                    return;
                }
                boolean z = c0142Bj.o;
                InterfaceC0454Ej interfaceC0454Ej = c0142Bj.e;
                C1429Nt c1429Nt = c0142Bj.d;
                if (z) {
                    Re3.f(null, c0142Bj.p > 0);
                    if (System.nanoTime() - c0142Bj.p >= c0142Bj.f) {
                        Re3.f(null, c0142Bj.o);
                        try {
                            c1429Nt.d();
                            interfaceC0454Ej.f();
                            c0142Bj.o = false;
                        } catch (C0350Dj unused) {
                            c0142Bj.p = System.nanoTime();
                        }
                    }
                    break;
                }
                if (!c0142Bj.o) {
                    interfaceC0454Ej = c1429Nt;
                }
                if (ja0.f.get()) {
                    throw new IllegalStateException("The buffer is submitted or canceled.");
                }
                ByteBuffer byteBuffer = ja0.c;
                C8000tl c8000tl = interfaceC0454Ej.read(byteBuffer);
                int i = c8000tl.a;
                if (i > 0) {
                    if (c0142Bj.r) {
                        byte[] bArr = c0142Bj.s;
                        if (bArr == null || bArr.length < i) {
                            c0142Bj.s = new byte[i];
                        }
                        int iPosition = byteBuffer.position();
                        byteBuffer.put(c0142Bj.s, 0, i);
                        byteBuffer.limit(byteBuffer.position()).position(iPosition);
                    }
                    Executor executor = c0142Bj.j;
                    long j = c8000tl.b;
                    if (executor != null && j - c0142Bj.u >= 200) {
                        c0142Bj.u = j;
                        C7131qW2 c7131qW2 = c0142Bj.k;
                        if (c0142Bj.v == 2) {
                            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
                            double dMax = 0.0d;
                            while (shortBufferAsShortBuffer.hasRemaining()) {
                                dMax = Math.max(dMax, Math.abs((int) shortBufferAsShortBuffer.get()));
                                c7131qW2 = c7131qW2;
                            }
                            C7131qW2 c7131qW3 = c7131qW2;
                            c0142Bj.t = dMax / 32767.0d;
                            if (c7131qW3 != null) {
                                executor.execute(new M7(7, c0142Bj, c7131qW3));
                            }
                        }
                    }
                    byteBuffer.limit(byteBuffer.position() + i);
                    long micros = TimeUnit.NANOSECONDS.toMicros(j);
                    if (ja0.f.get()) {
                        throw new IllegalStateException("The buffer is submitted or canceled.");
                    }
                    Re3.c(micros >= 0);
                    ja0.g = micros;
                    ja0.b();
                } else {
                    ja0.a();
                }
                c0142Bj.c();
                return;
            default:
                ((C0406Dx) this.Q).Z.remove((C9183yA) this.P);
                int iC = AbstractC0094Ax.C(((C0406Dx) this.Q).n0);
                if (iC != 5) {
                    if (iC != 6) {
                        if (iC != 7) {
                            return;
                        }
                    } else if (((C0406Dx) this.Q).X == 0) {
                        return;
                    }
                }
                if (!((C0406Dx) this.Q).v() || (cameraDevice = ((C0406Dx) this.Q).W) == null) {
                    return;
                }
                AbstractC7431re.a(cameraDevice);
                ((C0406Dx) this.Q).W = null;
                return;
        }
    }

    public void f(long j) {
        AbstractC8159uM.w((ArrayList) this.P, new C1873Sa(3, j), true);
        AbstractC8159uM.w((ArrayList) this.Q, new C1873Sa(4, j), true);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0068 A[LOOP:1: B:27:0x0065->B:29:0x0068, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0079  */
    /* JADX WARN: Code duplicated, block: B:34:0x0090 A[LOOP:2: B:30:0x0077->B:34:0x0090, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x008f A[SYNTHETIC] */
    public AW2 g(String str) throws Throwable {
        Cursor cursorQuery;
        Uri[] uriArr;
        int length;
        AW2[] aw2Arr;
        int i;
        AW2 aw2;
        Context context = (Context) this.P;
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = (Uri) this.Q;
        Uri uriBuildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri));
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                cursorQuery = contentResolver.query(uriBuildChildDocumentsUriUsingTree, new String[]{"document_id"}, null, null, null);
                while (cursorQuery.moveToNext()) {
                    try {
                        try {
                            arrayList.add(DocumentsContract.buildDocumentUriUsingTree(uri, cursorQuery.getString(0)));
                        } catch (Throwable th) {
                            th = th;
                            cursor = cursorQuery;
                            if (cursor != null) {
                                try {
                                    cursor.close();
                                } catch (RuntimeException e) {
                                    throw e;
                                } catch (Exception unused) {
                                }
                            }
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        e.toString();
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (RuntimeException e3) {
                                throw e3;
                            }
                        }
                        uriArr = (Uri[]) arrayList.toArray(new Uri[arrayList.size()]);
                        length = uriArr.length;
                        aw2Arr = new AW2[length];
                        for (i = 0; i < uriArr.length; i++) {
                            aw2Arr[i] = new AW2(context, uriArr[i], false, 18);
                        }
                        for (int i2 = 0; i2 < length; i2++) {
                            aw2 = aw2Arr[i2];
                            if (str.equals(AbstractC8606w13.c((Context) aw2.P, (Uri) aw2.Q, "_display_name"))) {
                                return aw2;
                            }
                        }
                        return null;
                    }
                }
                try {
                    cursorQuery.close();
                    uriArr = (Uri[]) arrayList.toArray(new Uri[arrayList.size()]);
                    length = uriArr.length;
                    aw2Arr = new AW2[length];
                    while (i < uriArr.length) {
                        aw2Arr[i] = new AW2(context, uriArr[i], false, 18);
                    }
                    while (i2 < length) {
                        aw2 = aw2Arr[i2];
                        if (str.equals(AbstractC8606w13.c((Context) aw2.P, (Uri) aw2.Q, "_display_name"))) {
                            return aw2;
                        }
                    }
                    return null;
                } catch (RuntimeException e4) {
                    throw e4;
                }
            } catch (Exception e5) {
                e = e5;
                cursorQuery = null;
            } catch (Throwable th2) {
                th = th2;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        }
    }

    public InterfaceC2611Zc1 j() {
        return (InterfaceC2611Zc1) ((C9126xy1) this.Q).getValue();
    }

    public ArrayList k(String str) {
        DW1 dw1G = DW1.g(1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
        if (str == null) {
            dw1G.A(1);
        } else {
            dw1G.q(1, str);
        }
        WorkDatabase workDatabase = (WorkDatabase) this.P;
        workDatabase.b();
        Cursor cursorN = workDatabase.n(dw1G, null);
        try {
            ArrayList arrayList = new ArrayList(cursorN.getCount());
            while (cursorN.moveToNext()) {
                arrayList.add(cursorN.isNull(0) ? null : cursorN.getString(0));
            }
            return arrayList;
        } finally {
            cursorN.close();
            dw1G.m();
        }
    }

    public synchronized C3212bs2 l(long j) {
        boolean z;
        C3479cs2 c3479cs2A;
        C3479cs2 c3479cs2;
        long j2;
        try {
            C3479cs2 c3479cs2D = d();
            long j3 = c3479cs2D.a;
            z = j3 <= 0 || j - j3 > 1200000;
            if (z) {
                C3479cs2 c3479cs2C = c(c3479cs2D);
                long j4 = c3479cs2D.a;
                c3479cs2A = new C3479cs2(c3479cs2C.e, j, j, j4 <= 0 ? -1L : j - j4, c3479cs2C.d);
            } else {
                c3479cs2A = C3479cs2.a(c3479cs2D, Math.max(j3, j), 0L, 0, 30);
            }
            c3479cs2 = c3479cs2A;
            this.Q = c3479cs2;
            ((NY) this.P).K(c3479cs2);
            j2 = c3479cs2.b;
        } catch (Throwable th) {
            throw th;
        }
        return new C3212bs2(j2, c3479cs2.c, AbstractC9316yf3.c(j - j2, 0L), c3479cs2.d, z);
    }

    public void m(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C9542zW2 c9542zW2 = new C9542zW2((String) it.next(), str);
            WorkDatabase workDatabase = (WorkDatabase) this.P;
            workDatabase.b();
            workDatabase.c();
            try {
                ((MY) this.Q).g(c9542zW2);
                workDatabase.p();
                workDatabase.k();
            } catch (Throwable th) {
                workDatabase.k();
                throw th;
            }
        }
    }

    public synchronized String n(long j, String str, boolean z) {
        try {
            f(j);
            ArrayList arrayListT = t(str);
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) this.Q).iterator();
            while (it.hasNext()) {
                arrayList.add(((C6146mq0) it.next()).a);
            }
            ArrayList arrayList2 = new ArrayList();
            int size = 0;
            for (C6414nq0 c6414nq0 : (ArrayList) this.P) {
                List list = c6414nq0.a;
                int i = size;
                while (true) {
                    if (list.size() + i > arrayListT.size()) {
                        i = -1;
                        break;
                    }
                    int size2 = list.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size2) {
                            break;
                        }
                        if (!AbstractC2894ag3.b(arrayListT.get(i + i2), list.get(i2))) {
                            break;
                        }
                        i2++;
                    }
                    i++;
                }
                if (i >= 0) {
                    arrayList2.add(c6414nq0);
                    arrayList.add(c6414nq0.b);
                    size = c6414nq0.a.size() + i;
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            if (z) {
                ((ArrayList) this.Q).clear();
                ((ArrayList) this.P).removeAll(AbstractC6552oM.t0(arrayList2));
            }
            return AbstractC6552oM.Q(AbstractC6552oM.C(arrayList), " ", null, null, null, 62);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.InterfaceC1906Si0
    public void p(Throwable th) {
        switch (this.O) {
            case 2:
                C0142Bj c0142Bj = (C0142Bj) this.Q;
                if (c0142Bj.l == ((C7288r60) this.P) && !(th instanceof IllegalStateException)) {
                    Executor executor = c0142Bj.j;
                    C7131qW2 c7131qW2 = c0142Bj.k;
                    if (executor != null && c7131qW2 != null) {
                        executor.execute(new M7(4, c7131qW2, th));
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:152:0x0278  */
    /* JADX WARN: Code duplicated, block: B:204:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:206:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:208:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:210:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:214:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:362:0x0405 A[ADDED_TO_REGION, EDGE_INSN: B:362:0x0405->B:218:0x0405 BREAK  A[LOOP:4: B:24:0x0050->B:364:0x0050], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x0157, code lost:
    
        r6 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(java.lang.String r38, java.util.ArrayList r39) {
        /*
            Method dump skipped, instruction units count: 1741
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AW2.q(java.lang.String, java.util.ArrayList):void");
    }

    public synchronized C3212bs2 r(long j) {
        C3479cs2 c3479cs2D = d();
        long j2 = c3479cs2D.a;
        if (j2 <= 0) {
            return null;
        }
        long j3 = j - j2;
        if (j3 > 1200000) {
            return new C3212bs2(0L, j3, 0L, c(c3479cs2D).d, true);
        }
        long j4 = c3479cs2D.b;
        return new C3212bs2(j4, c3479cs2D.c, AbstractC9316yf3.c(j - j4, 0L), c3479cs2D.d, false);
    }

    public synchronized void s(String str, C6950pq0 c6950pq0, long j) {
        f(j);
        ArrayList arrayListT = t(str);
        if (arrayListT.isEmpty()) {
            return;
        }
        AbstractC8159uM.w((ArrayList) this.P, new C2393Xa(20, arrayListT), true);
        ((ArrayList) this.P).add(new C6414nq0(arrayListT, c6950pq0.a(), j));
        while (((ArrayList) this.P).size() > 16) {
            ((ArrayList) this.P).remove(0);
        }
    }

    public String toString() {
        switch (this.O) {
            case TYPE_ENUM_VALUE:
                return "QualitySelector{preferredQualities=" + ((List) this.P) + ", fallbackStrategy=" + ((C1293Ml) this.Q) + "}";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ AW2(Object obj, Object obj2, boolean z, int i) {
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    public AW2(C2231Vl1 c2231Vl1) {
        this.O = 21;
        this.Q = new Fb3();
        this.P = c2231Vl1;
        C8770wd3.h0();
    }

    public AW2(NY ny) {
        this.O = 17;
        this.P = ny;
    }

    public AW2(HI0 hi0, InterfaceC2611Zc1 interfaceC2611Zc1) {
        this.O = 10;
        this.P = hi0;
        this.Q = T03.h(interfaceC2611Zc1, H53.Y);
    }

    public AW2(WorkDatabase workDatabase) {
        this.O = 0;
        this.P = workDatabase;
        this.Q = new MY(workDatabase, 6);
        new C6688or2(workDatabase, 20);
    }

    public AW2(ExecutorService executorService) {
        this.O = 15;
        this.Q = new C0242Ci(0);
        this.P = executorService;
    }

    public AW2(ArrayList arrayList) {
        Set setEmptySet;
        this.O = 7;
        ArrayList arrayList2 = new ArrayList();
        this.P = arrayList2;
        arrayList2.addAll(arrayList);
        if (arrayList.isEmpty()) {
            setEmptySet = Collections.emptySet();
        } else {
            HashSet hashSet = new HashSet(((C5101ix) ((PL1) arrayList.get(0))).c());
            for (int i = 1; i < arrayList.size(); i++) {
                hashSet.retainAll(((C5101ix) ((PL1) arrayList.get(i))).c());
            }
            setEmptySet = hashSet;
        }
        this.Q = setEmptySet;
    }

    public AW2(List list, C1293Ml c1293Ml) {
        this.O = 14;
        Re3.b("No preferred quality and fallback strategy.", (list.isEmpty() && c1293Ml == C1293Ml.c) ? false : true);
        this.P = Collections.unmodifiableList(new ArrayList(list));
        this.Q = c1293Ml;
    }

    public AW2(C9274yW2 c9274yW2) {
        this.O = 1;
        this.Q = c9274yW2;
        this.P = new F9(c9274yW2, 0);
    }

    public AW2(int i) {
        this.O = i;
        switch (i) {
            case TYPE_UINT32_VALUE:
                this.Q = new float[64];
                break;
            case 16:
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                this.P = new C8266uk1(new Reference[16]);
                this.Q = new ReferenceQueue();
                break;
            case 20:
                this.P = Collections.emptyList();
                this.Q = Collections.emptyList();
                break;
            default:
                this.P = new ArrayList();
                this.Q = new ArrayList();
                break;
        }
    }

    public AW2(C3937eb1 c3937eb1) {
        this.O = 11;
        this.Q = c3937eb1;
        this.P = new C3208br2(new Z91(c3937eb1, 17));
    }
}
