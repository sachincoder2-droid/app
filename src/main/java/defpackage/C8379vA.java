package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.InputConfiguration;
import android.util.Base64;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: vA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8379vA implements InterfaceC1905Si, InterfaceC2148Uq2, InterfaceC3496cx, InterfaceC6944po2, InterfaceC1108Kq1, InterfaceC1001Jp2, InterfaceC6330nX1, InterfaceC3272c60 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ C8379vA(KX kx, W30 w30) {
        this.O = 2;
        C0675Gm0 c0675Gm0 = C0675Gm0.c0;
        this.P = kx;
        this.Q = w30;
        this.R = c0675Gm0;
    }

    @Override // defpackage.InterfaceC3272c60
    public void a(Surface surface) {
        Executor executor;
        C5207jK2 c5207jK2 = (C5207jK2) this.P;
        int iC = AbstractC0094Ax.C(c5207jK2.P);
        C3229bx c3229bx = (C3229bx) this.Q;
        if (iC != 0) {
            if (iC == 1) {
                C1105Kp2 c1105Kp2 = (C1105Kp2) this.R;
                if (c1105Kp2.a()) {
                    Objects.toString(c1105Kp2, "EMPTY");
                    c3229bx.b(null);
                    c5207jK2.c();
                    return;
                } else {
                    c5207jK2.U = surface;
                    Objects.toString(surface);
                    c1105Kp2.b(surface, (Executor) c5207jK2.R, new C2281Vy(c5207jK2, 6));
                    c5207jK2.P = 4;
                    c3229bx.b((C8360v60) c5207jK2.T);
                    return;
                }
            }
            if (iC != 2) {
                if (iC == 3) {
                    if (((InterfaceC3272c60) c5207jK2.X) != null && (executor = (Executor) c5207jK2.W) != null) {
                        executor.execute(new PO1(13, c5207jK2, surface));
                    }
                    Objects.toString(surface);
                    return;
                }
                if (iC != 4) {
                    throw new IllegalStateException("State " + AbstractC7055qD2.A(c5207jK2.P) + " is not handled");
                }
            }
        }
        c3229bx.b(null);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x019d A[Catch: all -> 0x003e, TryCatch #1 {all -> 0x003e, blocks: (B:4:0x0018, B:10:0x0027, B:11:0x003b, B:15:0x0041, B:16:0x0047, B:18:0x004d, B:19:0x0062, B:20:0x00ac, B:22:0x00b3, B:23:0x00be, B:25:0x00cd, B:26:0x00d8, B:28:0x00de, B:29:0x00ea, B:30:0x0101, B:32:0x0107, B:34:0x011d, B:35:0x0130, B:36:0x0134, B:38:0x0153, B:40:0x0157, B:41:0x0160, B:46:0x017a, B:47:0x017f, B:48:0x018b, B:44:0x0167, B:51:0x018e, B:52:0x0193, B:54:0x0195, B:55:0x019c, B:56:0x019d, B:57:0x01b1), top: B:63:0x0018, inners: #0 }] */
    @Override // defpackage.InterfaceC1905Si
    /* JADX INFO: renamed from: apply */
    public InterfaceFutureC7364rO0 mo2apply(Object obj) {
        InterfaceFutureC7364rO0 c0831Hz0;
        CaptureRequest captureRequestBuild;
        InputConfiguration inputConfiguration;
        C9183yA c9183yA = (C9183yA) this.P;
        C6750p52 c6750p52 = (C6750p52) this.Q;
        CameraDevice cameraDevice = (CameraDevice) this.R;
        List list = (List) obj;
        synchronized (c9183yA.a) {
            try {
                int iC = AbstractC0094Ax.C(c9183yA.l);
                if (iC == 0 || iC == 1) {
                    c0831Hz0 = new C0831Hz0(new IllegalStateException("openCaptureSession() should not be possible in state: ".concat(AbstractC1329Mu.s(c9183yA.l))), 1);
                } else if (iC == 2) {
                    c9183yA.j.clear();
                    for (int i = 0; i < list.size(); i++) {
                        c9183yA.j.put((SX) c9183yA.k.get(i), (Surface) list.get(i));
                    }
                    c9183yA.l = 4;
                    C8915xA c8915xA = new C8915xA(2, Arrays.asList(c9183yA.d, new C8915xA(1, c6750p52.c)));
                    LQ lq = c6750p52.f.b;
                    C3500cy c3500cy = new C3500cy(lq, 14);
                    C1138Ky c1138Ky = (C1138Ky) lq.d(C3500cy.a0, C1138Ky.a());
                    c9183yA.i = c1138Ky;
                    c1138Ky.getClass();
                    List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(c1138Ky.a));
                    ArrayList arrayList = new ArrayList();
                    Iterator it = listUnmodifiableList.iterator();
                    while (true) {
                        captureRequestBuild = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        AbstractC9355yo2.m(it.next());
                        arrayList.add(null);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    if (it2.hasNext()) {
                        AbstractC9355yo2.m(it2.next());
                        throw null;
                    }
                    C6236nA c6236nA = new C6236nA(c6750p52.f);
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        c6236nA.c(((C6504oA) it3.next()).b);
                    }
                    ArrayList arrayList3 = new ArrayList();
                    String str = (String) ((LQ) c3500cy.P).d(C3500cy.c0, null);
                    for (C7468rm c7468rm : c6750p52.a) {
                        C8582vw1 c8582vw1C = c9183yA.c(c7468rm, c9183yA.j, str);
                        if (c9183yA.o.containsKey(c7468rm.a)) {
                            c8582vw1C.a.h(((Long) c9183yA.o.get(c7468rm.a)).longValue());
                        }
                        arrayList3.add(c8582vw1C);
                    }
                    ArrayList arrayListD = C9183yA.d(arrayList3);
                    C2668Zq2 c2668Zq2 = (C2668Zq2) c9183yA.e.P;
                    c2668Zq2.f = c8915xA;
                    C7821t52 c7821t52 = new C7821t52(arrayListD, c2668Zq2.d, new C8320uy(c2668Zq2, 1));
                    if (c6750p52.f.c == 5 && (inputConfiguration = c6750p52.g) != null) {
                        c7821t52.a.h(MA0.a(inputConfiguration));
                    }
                    try {
                        C6504oA c6504oAD = c6236nA.d();
                        if (cameraDevice != null) {
                            CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(c6504oAD.c);
                            Lf3.c(builderCreateCaptureRequest, (C7239qv1) c6504oAD.b);
                            captureRequestBuild = builderCreateCaptureRequest.build();
                        }
                        if (captureRequestBuild != null) {
                            c7821t52.a.g(captureRequestBuild);
                        }
                        c0831Hz0 = ((C2668Zq2) c9183yA.e.P).l(cameraDevice, c7821t52, c9183yA.k);
                    } catch (CameraAccessException e) {
                        c0831Hz0 = new C0831Hz0(e, 1);
                    }
                } else if (iC != 4) {
                    c0831Hz0 = new C0831Hz0(new CancellationException("openCaptureSession() not execute in state: ".concat(AbstractC1329Mu.s(c9183yA.l))), 1);
                } else {
                    c0831Hz0 = new C0831Hz0(new IllegalStateException("openCaptureSession() should not be possible in state: ".concat(AbstractC1329Mu.s(c9183yA.l))), 1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0831Hz0;
    }

    @Override // defpackage.InterfaceC2148Uq2
    public Object b() {
        BX bx = (BX) this.P;
        C6866pX1 c6866pX1 = (C6866pX1) bx.d;
        c6866pX1.getClass();
        C0674Gm c0674Gm = (C0674Gm) this.Q;
        EnumC3337cL1 enumC3337cL1 = c0674Gm.c;
        C1086Kl c1086Kl = (C1086Kl) this.R;
        String str = c1086Kl.a;
        if (Log.isLoggable("TRuntime.".concat("SQLiteEventStore"), 3)) {
            new StringBuilder("Storing event with priority=").append(enumC3337cL1);
        }
        ((Long) c6866pX1.g(new C8379vA(c6866pX1, c1086Kl, c0674Gm, 8))).getClass();
        bx.a.a(c0674Gm, 1, false);
        return null;
    }

    @Override // defpackage.InterfaceC1001Jp2
    public void c(C0258Cm c0258Cm) {
        XK1 xk1;
        C1563Pa1 c1563Pa1 = (C1563Pa1) this.P;
        c1563Pa1.getClass();
        Objects.toString(c0258Cm);
        boolean z = ((InterfaceC1657Py) this.Q).h().c() == 0;
        WK1 wk1 = (WK1) c1563Pa1.P;
        C6809pJ0 c6809pJ0 = wk1.Q;
        Size size = ((C1105Kp2) this.R).b;
        c6809pJ0.getClass();
        Objects.toString(c0258Cm);
        Objects.toString(size);
        c6809pJ0.f = c0258Cm.a;
        c6809pJ0.a = c0258Cm.b;
        int i = c0258Cm.c;
        c6809pJ0.b = i;
        c6809pJ0.e = size;
        c6809pJ0.c = z;
        c6809pJ0.d = c0258Cm.d;
        c6809pJ0.g = c0258Cm.e;
        if (i == -1 || ((xk1 = wk1.P) != null && (xk1 instanceof C1520Op2))) {
            wk1.R = true;
        } else {
            wk1.R = false;
        }
        wk1.a();
    }

    public void d() {
        OK1 ok1;
        AtomicReference atomicReference = ((WK1) ((C1563Pa1) this.P).P).T;
        do {
            ok1 = (OK1) this.Q;
            if (atomicReference.compareAndSet(ok1, null)) {
                ok1.c(VK1.O);
                break;
            }
        } while (atomicReference.get() == ok1);
        C2010Ti0 c2010Ti0 = ok1.e;
        if (c2010Ti0 != null) {
            c2010Ti0.cancel(false);
            ok1.e = null;
        }
        ((InterfaceC1657Py) this.R).j().g(ok1);
    }

    @Override // defpackage.InterfaceC1108Kq1
    public void m(C8795wi3 c8795wi3) {
        boolean zI = c8795wi3.i();
        String str = (String) this.P;
        I91 i91 = (I91) this.Q;
        Context context = (Context) this.R;
        if (!zI) {
            File file = AbstractC3806e6.a;
            Exception excF = c8795wi3.f();
            String simpleName = excF != null ? excF.getClass().getSimpleName() : null;
            if (simpleName == null) {
                simpleName = "-";
            }
            i91.getClass();
            AbstractC0094Ax.y(AbstractC0094Ax.n("PUSH token fetch failed (", str, "): ", simpleName, " present="), I91.e(context).length() > 0 ? "yes" : "no");
            return;
        }
        String str2 = (String) c8795wi3.g();
        String string = str2 != null ? AbstractC5868ln2.s0(str2).toString() : null;
        if (string == null) {
            string = "";
        }
        i91.getClass();
        String strE = I91.e(context);
        if (string.length() == 0 || string.equals(strE)) {
            return;
        }
        I91.d(context, string);
        File file2 = AbstractC3806e6.a;
        AbstractC3806e6.c("PUSH token present=yes " + (strE.length() == 0 ? "first" : "changed") + " (" + str + ")");
        NR1 nr1J = NR1.e0.j(context);
        AbstractC5030if3.f(nr1J.e, null, 0, new C8181uR1(nr1J, null), 3);
    }

    @Override // defpackage.InterfaceC3496cx
    public Object s(C3229bx c3229bx) {
        switch (this.O) {
            case 2:
                KX kx = (KX) this.P;
                kx.getClass();
                kx.b(new RunnableC8852wx(kx, (W30) this.Q, (C0675Gm0) this.R, c3229bx, 5), new RunnableC9441z8(1));
                return "Init GlRenderer";
            default:
                ((OK1) this.P).getClass();
                InterfaceC1449Ny interfaceC1449Ny = (InterfaceC1449Ny) this.Q;
                C7512rx c7512rx = new C7512rx(c3229bx, interfaceC1449Ny);
                ((List) this.R).add(c7512rx);
                interfaceC1449Ny.j(AbstractC3162bg3.b(), c7512rx);
                return "waitForCaptureResult";
        }
    }

    @Override // defpackage.InterfaceC6944po2
    public C8795wi3 t(Object obj) {
        String string;
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.P;
        String str = (String) this.Q;
        C0677Gm2 c0677Gm2 = (C0677Gm2) this.R;
        String str2 = (String) obj;
        C8097u70 c8097u70C = FirebaseMessaging.c(firebaseMessaging.b);
        C1678Qd0 c1678Qd0 = firebaseMessaging.a;
        c1678Qd0.a();
        String strC = "[DEFAULT]".equals(c1678Qd0.b) ? "" : c1678Qd0.c();
        String strC2 = firebaseMessaging.h.c();
        synchronized (c8097u70C) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i = C0677Gm2.e;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("token", str2);
                    jSONObject.put("appVersion", strC2);
                    jSONObject.put("timestamp", jCurrentTimeMillis);
                    string = jSONObject.toString();
                } catch (JSONException e) {
                    e.toString();
                    string = null;
                }
                if (string != null) {
                    SharedPreferences.Editor editorEdit = c8097u70C.a.edit();
                    editorEdit.putString(strC + "|T|" + str + "|*", string);
                    editorEdit.commit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c0677Gm2 == null || !str2.equals(c0677Gm2.a)) {
            C1678Qd0 c1678Qd1 = firebaseMessaging.a;
            c1678Qd1.a();
            if ("[DEFAULT]".equals(c1678Qd1.b)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    c1678Qd1.a();
                }
                Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
                intent.putExtra("token", str2);
                new NY(firebaseMessaging.b, 1).F(intent);
            }
        }
        return W83.k(str2);
    }

    public /* synthetic */ C8379vA(Context context) {
        this.O = 4;
        I91 i91 = I91.a;
        this.P = "connect";
        this.Q = i91;
        this.R = context;
    }

    public /* synthetic */ C8379vA(Object obj, Object obj2, Object obj3, int i) {
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
    }

    @Override // defpackage.InterfaceC6330nX1
    public Object apply(Object obj) {
        long jInsert;
        B60 b60;
        C6866pX1 c6866pX1;
        B60 b61;
        EnumC4699hR0 enumC4699hR0;
        EnumC4699hR0 enumC4699hR1;
        int i = 5;
        int i2 = 4;
        int i3 = 3;
        EnumC4699hR0 enumC4699hR2 = EnumC4699hR0.CACHE_FULL;
        int i4 = 2;
        Object obj2 = this.R;
        Object obj3 = this.Q;
        int i5 = 0;
        Object obj4 = this.P;
        int i6 = 1;
        switch (this.O) {
            case 8:
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                C6866pX1 c6866pX2 = (C6866pX1) obj4;
                long jSimpleQueryForLong = c6866pX2.c().compileStatement("PRAGMA page_size").simpleQueryForLong() * c6866pX2.c().compileStatement("PRAGMA page_count").simpleQueryForLong();
                C1190Ll c1190Ll = c6866pX2.R;
                C1086Kl c1086Kl = (C1086Kl) obj3;
                if (jSimpleQueryForLong >= c1190Ll.a) {
                    c6866pX2.w(1L, enumC4699hR2, c1086Kl.a);
                    return -1L;
                }
                C0674Gm c0674Gm = (C0674Gm) obj2;
                Long lD = C6866pX1.d(sQLiteDatabase, c0674Gm);
                if (lD != null) {
                    jInsert = lD.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", c0674Gm.a);
                    contentValues.put("priority", Integer.valueOf(AbstractC3605dL1.a(c0674Gm.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = c0674Gm.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                byte[] bArr2 = c1086Kl.c.b;
                int length = bArr2.length;
                int i7 = c1190Ll.e;
                boolean z = length <= i7;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", c1086Kl.a);
                contentValues2.put("timestamp_ms", Long.valueOf(c1086Kl.d));
                contentValues2.put("uptime_ms", Long.valueOf(c1086Kl.e));
                contentValues2.put("payload_encoding", c1086Kl.c.a.a);
                contentValues2.put("code", c1086Kl.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr2 : new byte[0]);
                long jInsert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z) {
                    int iCeil = (int) Math.ceil(((double) bArr2.length) / ((double) i7));
                    for (int i8 = 1; i8 <= iCeil; i8++) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, (i8 - 1) * i7, Math.min(i8 * i7, bArr2.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(jInsert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i8));
                        contentValues3.put("bytes", bArrCopyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(c1086Kl.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(jInsert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(jInsert2);
            case 9:
                Cursor cursor = (Cursor) obj;
                C6866pX1 c6866pX3 = (C6866pX1) obj4;
                c6866pX3.getClass();
                while (cursor.moveToNext()) {
                    long j = cursor.getLong(0);
                    int i9 = cursor.getInt(7) != 0 ? i6 : 0;
                    C4561gv1 c4561gv1 = new C4561gv1();
                    c4561gv1.f = new HashMap();
                    String string = cursor.getString(i6);
                    if (string != null) {
                        c4561gv1.a = string;
                        c4561gv1.d = Long.valueOf(cursor.getLong(i4));
                        c4561gv1.e = Long.valueOf(cursor.getLong(3));
                        if (i9 != 0) {
                            String string2 = cursor.getString(4);
                            if (string2 == null) {
                                b61 = C6866pX1.T;
                            } else {
                                b61 = new B60(string2);
                            }
                            c4561gv1.c = new C2737a60(b61, cursor.getBlob(5));
                            c6866pX1 = c6866pX3;
                        } else {
                            String string3 = cursor.getString(4);
                            if (string3 == null) {
                                b60 = C6866pX1.T;
                            } else {
                                b60 = new B60(string3);
                            }
                            Cursor cursorQuery = c6866pX3.c().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
                            try {
                                ArrayList arrayList = new ArrayList();
                                int length2 = 0;
                                while (cursorQuery.moveToNext()) {
                                    byte[] blob = cursorQuery.getBlob(0);
                                    arrayList.add(blob);
                                    length2 += blob.length;
                                }
                                byte[] bArr3 = new byte[length2];
                                int i10 = 0;
                                int length3 = 0;
                                while (i10 < arrayList.size()) {
                                    byte[] bArr4 = (byte[]) arrayList.get(i10);
                                    ArrayList arrayList2 = arrayList;
                                    C6866pX1 c6866pX4 = c6866pX3;
                                    System.arraycopy(bArr4, 0, bArr3, length3, bArr4.length);
                                    length3 += bArr4.length;
                                    i10++;
                                    arrayList = arrayList2;
                                    c6866pX3 = c6866pX4;
                                }
                                c6866pX1 = c6866pX3;
                                cursorQuery.close();
                                c4561gv1.c = new C2737a60(b60, bArr3);
                            } catch (Throwable th) {
                                cursorQuery.close();
                                throw th;
                            }
                        }
                        if (!cursor.isNull(6)) {
                            c4561gv1.b = Integer.valueOf(cursor.getInt(6));
                        }
                        ((List) obj3).add(new C4255fm(j, (C0674Gm) obj2, c4561gv1.f()));
                        c6866pX3 = c6866pX1;
                        i4 = 2;
                        i6 = 1;
                    } else {
                        throw new NullPointerException("Null transportName");
                    }
                }
                return null;
            default:
                Cursor cursor2 = (Cursor) obj;
                C6866pX1 c6866pX5 = (C6866pX1) obj4;
                c6866pX5.getClass();
                while (true) {
                    Map map = (Map) obj3;
                    if (cursor2.moveToNext()) {
                        String string4 = cursor2.getString(i5);
                        int i11 = cursor2.getInt(1);
                        EnumC4699hR0 enumC4699hR3 = EnumC4699hR0.REASON_UNKNOWN;
                        if (i11 != 0) {
                            if (i11 == 1) {
                                enumC4699hR3 = EnumC4699hR0.MESSAGE_TOO_OLD;
                            } else if (i11 == 2) {
                                enumC4699hR0 = enumC4699hR2;
                                enumC4699hR1 = enumC4699hR0;
                            } else if (i11 == i3) {
                                enumC4699hR3 = EnumC4699hR0.PAYLOAD_TOO_BIG;
                            } else if (i11 == i2) {
                                enumC4699hR3 = EnumC4699hR0.MAX_RETRIES_REACHED;
                            } else if (i11 == i) {
                                enumC4699hR3 = EnumC4699hR0.INVALID_PAYLOD;
                            } else if (i11 == 6) {
                                enumC4699hR3 = EnumC4699hR0.SERVER_ERROR;
                            } else {
                                AbstractC5312ji3.r(Integer.valueOf(i11), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                            }
                            enumC4699hR1 = enumC4699hR2;
                            enumC4699hR0 = enumC4699hR3;
                        } else {
                            enumC4699hR1 = enumC4699hR2;
                            enumC4699hR0 = enumC4699hR3;
                        }
                        long j2 = cursor2.getLong(2);
                        if (!map.containsKey(string4)) {
                            map.put(string4, new ArrayList());
                        }
                        ((List) map.get(string4)).add(new C4967iR0(j2, enumC4699hR0));
                        enumC4699hR2 = enumC4699hR1;
                        i = 5;
                        i2 = 4;
                        i3 = 3;
                        i5 = 0;
                    } else {
                        Iterator it = map.entrySet().iterator();
                        while (true) {
                            C5410k52 c5410k52 = (C5410k52) obj2;
                            if (it.hasNext()) {
                                Map.Entry entry2 = (Map.Entry) it.next();
                                int i12 = C5501kR0.c;
                                new ArrayList();
                                ((ArrayList) c5410k52.Q).add(new C5501kR0((String) entry2.getKey(), Collections.unmodifiableList((List) entry2.getValue())));
                            } else {
                                final long jA = c6866pX5.P.a();
                                SQLiteDatabase sQLiteDatabaseC = c6866pX5.c();
                                sQLiteDatabaseC.beginTransaction();
                                try {
                                    NB2 nb2 = (NB2) C6866pX1.F(sQLiteDatabaseC.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new InterfaceC6330nX1() { // from class: mX1
                                        @Override // defpackage.InterfaceC6330nX1
                                        public final Object apply(Object obj5) {
                                            Cursor cursor3 = (Cursor) obj5;
                                            cursor3.moveToNext();
                                            return new NB2(cursor3.getLong(0), jA);
                                        }
                                    });
                                    sQLiteDatabaseC.setTransactionSuccessful();
                                    sQLiteDatabaseC.endTransaction();
                                    c5410k52.P = nb2;
                                    c5410k52.R = new C6934pm0(new C0469Em2(c6866pX5.c().compileStatement("PRAGMA page_size").simpleQueryForLong() * c6866pX5.c().compileStatement("PRAGMA page_count").simpleQueryForLong(), C1190Ll.f.a));
                                    c5410k52.O = (String) c6866pX5.S.get();
                                    return new C5464kI((NB2) c5410k52.P, Collections.unmodifiableList((ArrayList) c5410k52.Q), (C6934pm0) c5410k52.R, (String) c5410k52.O);
                                } catch (Throwable th2) {
                                    sQLiteDatabaseC.endTransaction();
                                    throw th2;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }
}
