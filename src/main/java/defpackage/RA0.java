package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.media.MediaFormat;
import android.os.Bundle;
import android.view.Surface;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import com.google.android.gms.common.api.Status;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.InvocationTargetException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class RA0 implements InterfaceC2681Zu, InterfaceC1906Si0, InterfaceC0168Bp1, C22 {
    public static final C1747Qu1 R = new C1747Qu1();
    public static final C1643Pu1 S = new C1643Pu1();
    public final /* synthetic */ int O;
    public Object P;
    public Object Q;

    public /* synthetic */ RA0(int i, Object obj, Object obj2) {
        this.O = i;
        this.Q = obj;
        this.P = obj2;
    }

    public static RA0 j(Context context) {
        FileChannel channel;
        FileLock fileLockLock;
        try {
            channel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLockLock = channel.lock();
                try {
                    return new RA0(channel, fileLockLock, false, 6);
                } catch (IOException | Error | OverlappingFileLockException unused) {
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused2) {
                        }
                    }
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (IOException unused3) {
                        }
                    }
                    return null;
                }
            } catch (IOException | Error | OverlappingFileLockException unused4) {
                fileLockLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException unused5) {
            channel = null;
            fileLockLock = null;
        }
    }

    public static MH0 o(String str) {
        Object next;
        C5954m70 c5954m70 = MH0.R;
        C2974b0 c2974b0K = AbstractC0707Gu0.k(c5954m70, c5954m70);
        while (c2974b0K.hasNext()) {
            next = c2974b0K.next();
            if (AbstractC2894ag3.b(((MH0) next).name(), str)) {
                return (MH0) next;
            }
        }
        next = null;
        return (MH0) next;
    }

    @Override // defpackage.InterfaceC0168Bp1
    public InterfaceFutureC7364rO0 a() {
        return Kf3.i(new O2(this, 16));
    }

    @Override // defpackage.InterfaceC0168Bp1
    public void b(Executor executor, InterfaceC0064Ap1 interfaceC0064Ap1) {
        synchronized (((HashMap) this.Q)) {
            LO0 lo0 = (LO0) ((HashMap) this.Q).get(interfaceC0064Ap1);
            if (lo0 != null) {
                lo0.O.set(false);
            }
            LO0 lo1 = new LO0(executor, interfaceC0064Ap1);
            ((HashMap) this.Q).put(interfaceC0064Ap1, lo1);
            AbstractC3162bg3.g().execute(new RunnableC3524d3(this, lo0, lo1, 17));
        }
    }

    @Override // defpackage.InterfaceC2681Zu
    public void c(View view, float[] fArr) {
        C7672sY0.d(fArr);
        t(view, fArr);
    }

    @Override // defpackage.C22
    public int d(int i) {
        do {
            C5294jf0 c5294jf0 = (C5294jf0) this.Q;
            c5294jf0.b(i);
            i = ((BreakIterator) c5294jf0.e).preceding(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.P).charAt(i)));
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0103  */
    /* JADX WARN: Code duplicated, block: B:54:0x0105 A[Catch: all -> 0x00d4, TryCatch #0 {all -> 0x00d4, blocks: (B:33:0x00bb, B:34:0x00c1, B:60:0x0126, B:36:0x00c6, B:39:0x00cc, B:40:0x00d3, B:45:0x00da, B:47:0x00e8, B:48:0x00fb, B:51:0x00ff, B:54:0x0105, B:56:0x0109, B:57:0x0113, B:58:0x011e), top: B:74:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0109 A[Catch: all -> 0x00d4, TryCatch #0 {all -> 0x00d4, blocks: (B:33:0x00bb, B:34:0x00c1, B:60:0x0126, B:36:0x00c6, B:39:0x00cc, B:40:0x00d3, B:45:0x00da, B:47:0x00e8, B:48:0x00fb, B:51:0x00ff, B:54:0x0105, B:56:0x0109, B:57:0x0113, B:58:0x011e), top: B:74:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0113 A[Catch: all -> 0x00d4, TryCatch #0 {all -> 0x00d4, blocks: (B:33:0x00bb, B:34:0x00c1, B:60:0x0126, B:36:0x00c6, B:39:0x00cc, B:40:0x00d3, B:45:0x00da, B:47:0x00e8, B:48:0x00fb, B:51:0x00ff, B:54:0x0105, B:56:0x0109, B:57:0x0113, B:58:0x011e), top: B:74:0x00bb }] */
    @Override // defpackage.InterfaceC1906Si0
    public void e(Object obj) {
        boolean z;
        C6397nm c6397nm;
        boolean z2;
        boolean z3 = false;
        C6397nm c6397nmP = null;
        switch (this.O) {
            case 5:
                return;
            case TYPE_SFIXED32_VALUE:
                InterfaceC3807e60 interfaceC3807e60 = (InterfaceC3807e60) obj;
                Objects.toString(interfaceC3807e60);
                if (interfaceC3807e60 == null) {
                    return;
                }
                Re3.f(null, ((VO1) this.Q).V == ((C5207jK2) this.P));
                Re3.f(null, ((VO1) this.Q).B == null);
                VO1 vo1 = (VO1) this.Q;
                C5207jK2 c5207jK2 = (C5207jK2) this.P;
                vo1.getClass();
                C8360v60 c8360v60 = (C8360v60) c5207jK2.T;
                vo1.B = c8360v60;
                ((InterfaceC4677hL2) c8360v60.g).c();
                MediaFormat mediaFormat = vo1.B.d;
                if (mediaFormat.containsKey("bitrate")) {
                    mediaFormat.getInteger("bitrate");
                }
                int i = 4;
                Surface surface = c5207jK2.P != 4 ? null : (Surface) c5207jK2.U;
                vo1.x = surface;
                vo1.y(surface);
                ExecutorC3804e52 executorC3804e52 = vo1.c;
                JO1 jo1 = new JO1(vo1);
                c5207jK2.W = executorC3804e52;
                c5207jK2.X = jo1;
                Z03.a(Z03.h((InterfaceFutureC7364rO0) c5207jK2.a0), new YJ1(vo1, c5207jK2), executorC3804e52);
                VO1 vo2 = (VO1) this.Q;
                synchronized (vo2.f) {
                    try {
                        switch (vo2.h.ordinal()) {
                            case 0:
                                vo2.z(UO1.R);
                                z = false;
                                i = 0;
                                c6397nm = null;
                                break;
                            case 1:
                                z = false;
                                if (vo2.k != null) {
                                    i = 0;
                                    c6397nm = null;
                                } else if (vo2.a0 == 3) {
                                    c6397nm = vo2.l;
                                    vo2.l = null;
                                    vo2.w();
                                    Set set = VO1.b0;
                                } else {
                                    i = 0;
                                    c6397nmP = vo2.p(vo2.h);
                                    c6397nm = null;
                                }
                                break;
                            case 2:
                                z = true;
                                if (vo2.k != null) {
                                    i = 0;
                                    c6397nm = null;
                                } else if (vo2.a0 == 3) {
                                    c6397nm = vo2.l;
                                    vo2.l = null;
                                    vo2.w();
                                    Set set2 = VO1.b0;
                                } else {
                                    i = 0;
                                    c6397nmP = vo2.p(vo2.h);
                                    c6397nm = null;
                                }
                                break;
                            case 3:
                            case 7:
                                throw new AssertionError("Incorrectly invoke onConfigured() in state " + vo2.h);
                            case 4:
                                z2 = false;
                                Re3.f("Unexpectedly invoke onConfigured() when there's a non-persistent in-progress recording", vo2.n());
                                i = 0;
                                z3 = true;
                                z = z2;
                                c6397nm = null;
                                break;
                            case 5:
                                z2 = true;
                                Re3.f("Unexpectedly invoke onConfigured() when there's a non-persistent in-progress recording", vo2.n());
                                i = 0;
                                z3 = true;
                                z = z2;
                                c6397nm = null;
                                break;
                            case 6:
                                if (!vo2.g) {
                                    throw new AssertionError("Unexpectedly invoke onConfigured() in a STOPPING state when it's not waiting for a new surface.");
                                }
                                z = false;
                                i = 0;
                                c6397nm = null;
                                break;
                                break;
                            default:
                                z = false;
                                i = 0;
                                c6397nm = null;
                                break;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z3) {
                    vo2.E(vo2.n, true);
                    vo2.B.k();
                    if (z) {
                        vo2.B.e();
                        return;
                    }
                    return;
                }
                if (c6397nmP != null) {
                    vo2.C(c6397nmP, z);
                    return;
                } else {
                    if (c6397nm != null) {
                        vo2.i(c6397nm, i);
                        return;
                    }
                    return;
                }
            case TYPE_SINT32_VALUE:
                Re3.f(null, ((C3229bx) this.P).b(null));
                return;
            default:
                Re3.f("Unexpected result from SurfaceRequest. Surface was provided twice.", ((C0154Bm) obj).a != 3);
                ((SurfaceTexture) this.P).release();
                C5171jB2 c5171jB2 = ((TextureViewSurfaceTextureListenerC4905iB2) this.Q).O;
                if (c5171jB2.j != null) {
                    c5171jB2.j = null;
                    return;
                }
                return;
        }
    }

    @Override // defpackage.C22
    public int f(int i) {
        do {
            C5294jf0 c5294jf0 = (C5294jf0) this.Q;
            c5294jf0.b(i);
            i = ((BreakIterator) c5294jf0.e).following(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.P).charAt(i - 1)));
        return i;
    }

    @Override // defpackage.InterfaceC0168Bp1
    public void g(InterfaceC0064Ap1 interfaceC0064Ap1) {
        synchronized (((HashMap) this.Q)) {
            try {
                LO0 lo0 = (LO0) ((HashMap) this.Q).remove(interfaceC0064Ap1);
                if (lo0 != null) {
                    lo0.O.set(false);
                    AbstractC3162bg3.g().execute(new RunnableC6485o60(16, this, lo0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.C22
    public int h(int i) {
        CharSequence charSequence;
        do {
            C5294jf0 c5294jf0 = (C5294jf0) this.Q;
            c5294jf0.b(i);
            i = ((BreakIterator) c5294jf0.e).following(i);
            if (i != -1) {
                charSequence = (CharSequence) this.P;
                if (i == charSequence.length()) {
                }
            }
            return -1;
        } while (Character.isWhitespace(charSequence.charAt(i)));
        return i;
    }

    @Override // defpackage.C22
    public int i(int i) {
        do {
            C5294jf0 c5294jf0 = (C5294jf0) this.Q;
            c5294jf0.b(i);
            i = ((BreakIterator) c5294jf0.e).preceding(i);
            if (i == -1 || i == 0) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.P).charAt(i - 1)));
        return i;
    }

    public void k(Object obj, String str) {
        ((ArrayList) this.P).add(NK.g(str, "=", String.valueOf(obj)));
    }

    public int l(ArrayList arrayList, Executor executor, C7780sx c7780sx) {
        return ((CameraCaptureSession) this.P).captureBurst(arrayList, new C7780sx(executor, c7780sx), ((C8052ty) this.Q).a);
    }

    public CctBackendFactory m(String str) {
        Bundle bundle;
        Map mapEmptyMap;
        ServiceInfo serviceInfo;
        if (((Map) this.Q) == null) {
            Context context = (Context) this.P;
            try {
                PackageManager packageManager = context.getPackageManager();
                bundle = (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128)) == null) ? null : serviceInfo.metaData;
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (bundle == null) {
                mapEmptyMap = Collections.emptyMap();
            } else {
                HashMap map = new HashMap();
                for (String str2 : bundle.keySet()) {
                    Object obj = bundle.get(str2);
                    if ((obj instanceof String) && str2.startsWith("backend:")) {
                        for (String str3 : ((String) obj).split(",", -1)) {
                            String strTrim = str3.trim();
                            if (!strTrim.isEmpty()) {
                                map.put(strTrim, str2.substring(8));
                            }
                        }
                    }
                }
                mapEmptyMap = map;
            }
            this.Q = mapEmptyMap;
        }
        String str4 = (String) ((Map) this.Q).get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException unused2) {
            StringBuilder sb = new StringBuilder("Class ");
            sb.append(str4);
            sb.append(" is not found.");
            return null;
        } catch (IllegalAccessException unused3) {
            StringBuilder sb2 = new StringBuilder("Could not instantiate ");
            sb2.append(str4);
            sb2.append(".");
            return null;
        } catch (InstantiationException unused4) {
            StringBuilder sb3 = new StringBuilder("Could not instantiate ");
            sb3.append(str4);
            sb3.append(".");
            return null;
        } catch (NoSuchMethodException unused5) {
            "Could not instantiate ".concat(str4);
            return null;
        } catch (InvocationTargetException unused6) {
            "Could not instantiate ".concat(str4);
            return null;
        }
    }

    public InputMethodManager n() {
        return (InputMethodManager) ((InterfaceC2793aJ0) this.Q).getValue();
    }

    @Override // defpackage.InterfaceC1906Si0
    public void p(Throwable th) {
        C6397nm c6397nm;
        switch (this.O) {
            case 5:
                AbstractC3672db3.d();
                C8890x5 c8890x5 = (C8890x5) this.Q;
                if (((C8157uL1) this.P) == ((C8157uL1) c8890x5.c)) {
                    c8890x5.c = null;
                    return;
                }
                return;
            case TYPE_SFIXED32_VALUE:
                Objects.toString(th);
                VO1 vo1 = (VO1) this.Q;
                synchronized (vo1.f) {
                    try {
                        c6397nm = null;
                        switch (vo1.h.ordinal()) {
                            case 1:
                            case 2:
                                C6397nm c6397nm2 = vo1.l;
                                vo1.l = null;
                                c6397nm = c6397nm2;
                            case 0:
                                if (vo1.j != -1) {
                                    vo1.j = -1;
                                    vo1.a.d(new C8272um(-1, VO1.l(vo1.h), vo1.p));
                                }
                                vo1.z(UO1.W);
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                                throw new AssertionError("Encountered encoder setup error while in unexpected state " + vo1.h + ": " + th);
                            default:
                                break;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (c6397nm != null) {
                    vo1.i(c6397nm, 7);
                    return;
                }
                return;
            case TYPE_SINT32_VALUE:
                if (th instanceof C0897Ip2) {
                    Re3.f(null, ((InterfaceFutureC7364rO0) this.Q).cancel(false));
                    return;
                } else {
                    Re3.f(null, ((C3229bx) this.P).b(null));
                    return;
                }
            default:
                throw new IllegalStateException("SurfaceReleaseFuture did not complete nicely.", th);
        }
    }

    public void q(B83 b83) {
        ((C1807Rj1) this.P).i(b83);
        boolean z = b83 instanceof C1747Qu1;
        C52 c52 = (C52) this.Q;
        if (z) {
            c52.j((C1747Qu1) b83);
        } else if (b83 instanceof C1539Ou1) {
            c52.k(((C1539Ou1) b83).a);
        }
    }

    public void r() {
        try {
            ((FileLock) this.Q).release();
            ((FileChannel) this.P).close();
        } catch (IOException unused) {
        }
    }

    public int s(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return ((CameraCaptureSession) this.P).setRepeatingRequest(captureRequest, new C7780sx(executor, captureCallback), ((C8052ty) this.Q).a);
    }

    public void t(View view, float[] fArr) {
        Object parent = view.getParent();
        boolean z = parent instanceof View;
        float[] fArr2 = (float[]) this.P;
        if (z) {
            t((View) parent, fArr);
            float f = -view.getScrollX();
            float f2 = -view.getScrollY();
            C7672sY0.d(fArr2);
            C7672sY0.h(f, f2, 0.0f, fArr2);
            AbstractC0834Ia.e(fArr, fArr2);
            float left = view.getLeft();
            float top = view.getTop();
            C7672sY0.d(fArr2);
            C7672sY0.h(left, top, 0.0f, fArr2);
            AbstractC0834Ia.e(fArr, fArr2);
        } else {
            int[] iArr = (int[]) this.Q;
            view.getLocationInWindow(iArr);
            float f3 = -view.getScrollX();
            float f4 = -view.getScrollY();
            C7672sY0.d(fArr2);
            C7672sY0.h(f3, f4, 0.0f, fArr2);
            AbstractC0834Ia.e(fArr, fArr2);
            float f5 = iArr[0];
            float f6 = iArr[1];
            C7672sY0.d(fArr2);
            C7672sY0.h(f5, f6, 0.0f, fArr2);
            AbstractC0834Ia.e(fArr, fArr2);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        AbstractC4738ha3.g(matrix, fArr2);
        AbstractC0834Ia.e(fArr, fArr2);
    }

    public String toString() {
        switch (this.O) {
            case TYPE_UINT32_VALUE:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.Q.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.P;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void u(boolean z, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (((Map) this.P)) {
            map = new HashMap((Map) this.P);
        }
        synchronized (((Map) this.Q)) {
            map2 = new HashMap((Map) this.Q);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                AbstractC9355yo2.m(entry.getKey());
                throw null;
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((C2272Vv2) entry2.getKey()).c(new C8771we(status));
            }
        }
    }

    public void v(String str) {
        String str2 = (String) this.Q;
        if (str2 == null) {
            return;
        }
        str2.concat(str);
    }

    public /* synthetic */ RA0(int i, boolean z) {
        this.O = i;
    }

    public RA0(EditText editText) {
        this.O = 7;
        this.P = editText;
        I50 i50 = new I50(editText);
        this.Q = i50;
        editText.addTextChangedListener(i50);
        if (C8355v50.b == null) {
            synchronized (C8355v50.a) {
                try {
                    if (C8355v50.b == null) {
                        C8355v50 c8355v50 = new C8355v50();
                        try {
                            C8355v50.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, C8355v50.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        C8355v50.b = c8355v50;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        editText.setEditableFactory(C8355v50.b);
    }

    public /* synthetic */ RA0(Object obj, Object obj2, boolean z, int i) {
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    public /* synthetic */ RA0(Object obj) {
        this.O = 13;
        Je3.h(obj);
        this.Q = obj;
        this.P = new ArrayList();
    }

    public RA0(String str, String str2) {
        this.O = 9;
        Object[] objArr = {str, 23};
        if (str.length() <= 23) {
            this.P = str;
            this.Q = (str2 == null || str2.length() <= 0) ? null : str2;
            return;
        }
        throw new IllegalArgumentException(String.format("tag \"%s\" is longer than the %d character maximum", objArr));
    }

    public RA0(Context context, MH0 mh0) {
        this.O = 10;
        this.P = mh0;
        this.Q = context.getSharedPreferences("hunter_stt_language", 0);
    }

    public RA0(int i) {
        this.O = i;
        switch (i) {
            case 11:
                this.P = new C1807Rj1();
                this.Q = new HashMap();
                break;
            case 16:
                this.P = new LinkedHashMap();
                this.Q = new LinkedHashMap();
                break;
            case 21:
                this.P = Collections.synchronizedMap(new WeakHashMap());
                this.Q = Collections.synchronizedMap(new WeakHashMap());
                break;
            default:
                this.P = new C1807Rj1();
                this.Q = new C52();
                q(S);
                break;
        }
    }

    public RA0(CameraCaptureSession cameraCaptureSession, C8052ty c8052ty) {
        this.O = 4;
        cameraCaptureSession.getClass();
        this.P = cameraCaptureSession;
        this.Q = c8052ty;
    }

    public RA0(View view) {
        this.O = 0;
        this.P = view;
        this.Q = AbstractC3969eh3.a(new QA0(this, 1));
    }

    public RA0(Context context) {
        this.O = 12;
        this.Q = null;
        this.P = context;
    }

    public RA0(float[] fArr) {
        this.O = 3;
        this.P = fArr;
        this.Q = new int[2];
    }
}
