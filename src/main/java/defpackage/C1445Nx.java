package defpackage;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import com.getmaya.android.ui.facelock.WatchmanActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Nx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1445Nx implements InterfaceC3496cx, EN, InterfaceC1108Kq1, InterfaceC1550Ox0, InterfaceC4442gU, InterfaceC6330nX1, InterfaceC1905Si, InterfaceC2148Uq2, InterfaceC5098iw0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ C1445Nx(int i, Object obj, Object obj2) {
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    @Override // defpackage.InterfaceC6330nX1
    public Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        C6866pX1 c6866pX1 = (C6866pX1) this.P;
        C1190Ll c1190Ll = c6866pX1.R;
        int i = c1190Ll.b;
        C0674Gm c0674Gm = (C0674Gm) this.Q;
        ArrayList arrayListM = c6866pX1.m(sQLiteDatabase, c0674Gm, i);
        for (EnumC3337cL1 enumC3337cL1 : EnumC3337cL1.values()) {
            if (enumC3337cL1 != c0674Gm.c) {
                int size = c1190Ll.b - arrayListM.size();
                if (size <= 0) {
                    break;
                }
                C7398rW2 c7398rW2A = C0674Gm.a();
                c7398rW2A.R(c0674Gm.a);
                if (enumC3337cL1 == null) {
                    throw new NullPointerException("Null priority");
                }
                c7398rW2A.R = enumC3337cL1;
                c7398rW2A.Q = c0674Gm.b;
                arrayListM.addAll(c6866pX1.m(sQLiteDatabase, c7398rW2A.e(), size));
            }
        }
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i2 = 0; i2 < arrayListM.size(); i2++) {
            sb.append(((C4255fm) arrayListM.get(i2)).a);
            if (i2 < arrayListM.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        Cursor cursorQuery = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                long j = cursorQuery.getLong(0);
                Set hashSet = (Set) map.get(Long.valueOf(j));
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map.put(Long.valueOf(j), hashSet);
                }
                hashSet.add(new C6598oX1(cursorQuery.getString(1), cursorQuery.getString(2)));
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        cursorQuery.close();
        ListIterator listIterator = arrayListM.listIterator();
        while (listIterator.hasNext()) {
            C4255fm c4255fm = (C4255fm) listIterator.next();
            if (map.containsKey(Long.valueOf(c4255fm.a))) {
                C4561gv1 c4561gv1C = c4255fm.c.c();
                long j2 = c4255fm.a;
                for (C6598oX1 c6598oX1 : (Set) map.get(Long.valueOf(j2))) {
                    c4561gv1C.c(c6598oX1.a, c6598oX1.b);
                }
                listIterator.set(new C4255fm(j2, c4255fm.b, c4561gv1C.f()));
            }
        }
        return arrayListM;
    }

    @Override // defpackage.InterfaceC2148Uq2
    public Object b() {
        switch (this.O) {
            case TYPE_ENUM_VALUE:
                C6866pX1 c6866pX1 = (C6866pX1) ((GI2) this.P).c;
                c6866pX1.getClass();
                Iterable iterable = (Iterable) this.Q;
                if (iterable.iterator().hasNext()) {
                    c6866pX1.c().compileStatement("DELETE FROM events WHERE _id in " + C6866pX1.C(iterable)).execute();
                    break;
                }
                break;
            default:
                GI2 gi2 = (GI2) this.P;
                gi2.getClass();
                for (Map.Entry entry : ((Map) this.Q).entrySet()) {
                    ((C6866pX1) gi2.i).w(((Integer) entry.getValue()).intValue(), EnumC4699hR0.INVALID_PAYLOD, (String) entry.getKey());
                }
                break;
        }
        return null;
    }

    @Override // defpackage.InterfaceC5098iw0
    public void c(D52 d52) throws Exception {
        Object nu1;
        Bitmap bitmapCreateBitmap;
        Object value;
        Bitmap bitmapCreateBitmap2;
        WatchmanActivity watchmanActivity = (WatchmanActivity) this.P;
        String str = (String) this.Q;
        WatchmanActivity watchmanActivity2 = WatchmanActivity.q0;
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - watchmanActivity.m0 >= 1000) {
                watchmanActivity.m0 = jElapsedRealtime;
                Q90 q90B = Q90.m.b(watchmanActivity.getApplicationContext());
                if (q90B != null) {
                    try {
                        nu1 = d52.z();
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    if (nu1 instanceof NU1) {
                        nu1 = null;
                    }
                    Bitmap bitmap = (Bitmap) nu1;
                    if (bitmap == null) {
                        bitmapCreateBitmap = null;
                    } else {
                        try {
                            int iB = d52.S.b();
                            if (iB == 0) {
                                bitmapCreateBitmap = bitmap;
                            } else {
                                int width = bitmap.getWidth();
                                int height = bitmap.getHeight();
                                Matrix matrix = new Matrix();
                                matrix.postRotate(iB);
                                bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
                                if (bitmapCreateBitmap != bitmap) {
                                    bitmap.recycle();
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                File file = AbstractC3806e6.a;
                                AbstractC3806e6.c("WATCHMAN frame failed " + th.getClass().getSimpleName());
                            } finally {
                                d52.close();
                            }
                        }
                    }
                    if (bitmapCreateBitmap != null) {
                        try {
                            ArrayList arrayListB = Q90.b(q90B, bitmapCreateBitmap, watchmanActivity.l0);
                            C2544Yl2 c2544Yl2 = watchmanActivity.i0;
                            do {
                                value = c2544Yl2.getValue();
                            } while (!c2544Yl2.h(value, C9522zR2.a((C9522zR2) value, 0, 0, null, arrayListB.size(), null, 23)));
                            C0835Ia0 c0835Ia0M = C0835Ia0.b.m(watchmanActivity.getApplicationContext());
                            C3264c42 c3264c42 = watchmanActivity.k0;
                            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(arrayListB, 10));
                            Iterator it = arrayListB.iterator();
                            while (it.hasNext()) {
                                C3401cb0 c3401cb0 = ((P90) it.next()).b;
                                EnumC2866ab0 enumC2866ab0 = c3401cb0.a;
                                C3134bb0 c3134bb0 = c3401cb0.b;
                                String str2 = c3134bb0 != null ? c3134bb0.a : null;
                                String str3 = c3134bb0 != null ? c3134bb0.b : null;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                String str4 = c3134bb0 != null ? c3134bb0.c : null;
                                if (str4 == null) {
                                    str4 = "";
                                }
                                arrayList.add(new KR2(enumC2866ab0, str2, str3, str4));
                            }
                            IR2 ir2B = c3264c42.b(arrayList, jElapsedRealtime, c0835Ia0M.a.getBoolean("watch_known", false) || watchmanActivity.p0);
                            if (ir2B != null) {
                                if (AbstractC2894ag3.b(str, "front")) {
                                    int width2 = bitmapCreateBitmap.getWidth();
                                    int height2 = bitmapCreateBitmap.getHeight();
                                    Matrix matrix2 = new Matrix();
                                    matrix2.preScale(-1.0f, 1.0f);
                                    bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, width2, height2, matrix2, true);
                                } else {
                                    bitmapCreateBitmap2 = null;
                                }
                                byte[] bArrR = C1799Rh1.r(bitmapCreateBitmap2 == null ? bitmapCreateBitmap : bitmapCreateBitmap2, 1080, 4);
                                if (bitmapCreateBitmap2 != null) {
                                    bitmapCreateBitmap2.recycle();
                                }
                                AbstractC5030if3.f(watchmanActivity.j0, null, 0, new DR2(watchmanActivity, ir2B, bArrR, null), 3);
                            }
                            bitmapCreateBitmap.recycle();
                        } catch (Throwable th3) {
                            bitmapCreateBitmap.recycle();
                            throw th3;
                        }
                    }
                }
            }
            d52.close();
        } catch (Throwable th4) {
            th = th4;
            File file2 = AbstractC3806e6.a;
            AbstractC3806e6.c("WATCHMAN frame failed " + th.getClass().getSimpleName());
        }
    }

    @Override // defpackage.InterfaceC1550Ox0
    public void d(InterfaceC1654Px0 interfaceC1654Px0) {
        switch (this.O) {
            case 6:
                NY ny = (NY) this.P;
                ny.getClass();
                ((InterfaceC1550Ox0) this.Q).d(ny);
                break;
            default:
                C7937tX1 c7937tX1 = (C7937tX1) this.P;
                c7937tX1.getClass();
                ((InterfaceC1550Ox0) this.Q).d(c7937tX1);
                break;
        }
    }

    @Override // defpackage.EN
    public Object h(C8890x5 c8890x5) {
        switch (this.O) {
            case 3:
                String str = (String) this.P;
                C7092qN c7092qN = (C7092qN) this.Q;
                try {
                    Trace.beginSection(str);
                    return c7092qN.f.h(c8890x5);
                } finally {
                    Trace.endSection();
                }
            default:
                return new C2125Ul((String) this.P, ((C5407k5) this.Q).f((Context) c8890x5.b(Context.class)));
        }
    }

    @Override // defpackage.InterfaceC4442gU
    public Object k(C8795wi3 c8795wi3) {
        AW2 aw2 = (AW2) this.P;
        String str = (String) this.Q;
        synchronized (aw2) {
            ((C0242Ci) aw2.Q).remove(str);
        }
        return c8795wi3;
    }

    @Override // defpackage.InterfaceC1108Kq1
    public void m(C8795wi3 c8795wi3) {
        ((V60) this.P).a((Intent) this.Q);
    }

    @Override // defpackage.InterfaceC3496cx
    public Object s(C3229bx c3229bx) {
        switch (this.O) {
            case 0:
                ((C1757Qx) this.P).getClass();
                ((C6236nA) this.Q).b(new C1653Px(c3229bx, 0));
                return "submitStillCapture";
            case 1:
                C1038Jz c1038Jz = (C1038Jz) this.P;
                Executor executor = c1038Jz.d;
                executor.execute(new RunnableC6981py(1, SystemClock.elapsedRealtime(), c1038Jz, (Context) this.Q, executor, c3229bx));
                return "CameraX initInternal";
            case 7:
                C6014mL1 c6014mL1 = (C6014mL1) this.P;
                C1038Jz c1038Jz2 = (C1038Jz) this.Q;
                synchronized (c6014mL1.a) {
                    C2010Ti0 c2010Ti0B = C2010Ti0.b(C0831Hz0.Q);
                    O2 o2 = new O2(c1038Jz2, 24);
                    ExecutorC3510d00 executorC3510d00B = AbstractC3162bg3.b();
                    c2010Ti0B.getClass();
                    Z03.a(Z03.n(c2010Ti0B, o2, executorC3510d00B), new C7131qW2(12, c3229bx, c1038Jz2), AbstractC3162bg3.b());
                    break;
                }
                return "ProcessCameraProvider-initializeCameraX";
            case 11:
                C1105Kp2 c1105Kp2 = (C1105Kp2) this.P;
                c1105Kp2.getClass();
                ((AtomicReference) this.Q).set(c3229bx);
                return "SurfaceRequest-surface-recreation(" + c1105Kp2.hashCode() + ")";
            case TYPE_UINT32_VALUE:
                C5171jB2 c5171jB2 = (C5171jB2) this.P;
                C1105Kp2 c1105Kp3 = c5171jB2.h;
                ExecutorC3510d00 executorC3510d00B2 = AbstractC3162bg3.b();
                C2281Vy c2281Vy = new C2281Vy(c3229bx, 5);
                Surface surface = (Surface) this.Q;
                c1105Kp3.b(surface, executorC3510d00B2, c2281Vy);
                return "provideSurface[request=" + c5171jB2.h + " surface=" + surface + "]";
            default:
                ((C3338cL2) this.P).getClass();
                Integer numValueOf = Integer.valueOf(c3229bx.hashCode());
                C5946m52 c5946m52 = (C5946m52) this.Q;
                c5946m52.b.g.a.put("androidx.camera.video.VideoCapture.streamUpdate", numValueOf);
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                ZK2 zk2 = new ZK2(atomicBoolean, c3229bx, c5946m52);
                c3229bx.a(new RunnableC3524d3(atomicBoolean, c5946m52, zk2, 23), AbstractC3162bg3.b());
                c5946m52.b.b(zk2);
                return String.format("%s[0x%x]", "androidx.camera.video.VideoCapture.streamUpdate", Integer.valueOf(c3229bx.hashCode()));
        }
    }

    @Override // defpackage.InterfaceC6330nX1
    public InterfaceFutureC7364rO0 apply(Object obj) {
        List list = (List) obj;
        ((C2668Zq2) this.P).toString();
        if (list.contains(null)) {
            return new C0831Hz0(new RX((SX) ((List) this.Q).get(list.indexOf(null)), "Surface closed"), 1);
        }
        if (list.isEmpty()) {
            return new C0831Hz0(new IllegalArgumentException("Unable to open capture session without surfaces"), 1);
        }
        return Z03.f(list);
    }
}
