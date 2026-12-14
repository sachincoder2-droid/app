package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.media.Image;
import android.media.ImageReader;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: renamed from: rb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7416rb implements InterfaceC1654Px0, InterfaceC1906Si0 {
    public final /* synthetic */ int O;
    public boolean P;
    public Object Q;
    public Object R;

    public C7416rb(C9252yR0 c9252yR0, YJ1 yj1) {
        this.O = 6;
        this.Q = c9252yR0;
        this.R = yj1;
    }

    public static final void d(C7416rb c7416rb) {
        ((C4249fk1) c7416rb.Q).a();
        int i = 0;
        c7416rb.P = false;
        C8266uk1 c8266uk1 = (C8266uk1) c7416rb.R;
        int i2 = c8266uk1.Q;
        if (i2 > 0) {
            Object[] objArr = c8266uk1.O;
            do {
                ((InterfaceC0035Ai0) objArr[i]).a();
                i++;
            } while (i < i2);
        }
        c8266uk1.h();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[LOOP:0: B:5:0x000f->B:19:0x0060, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0063 A[SYNTHETIC] */
    public static final void f(C7416rb c7416rb) {
        C4249fk1 c4249fk1 = (C4249fk1) c7416rb.Q;
        Object[] objArr = c4249fk1.b;
        long[] jArr = c4249fk1.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            C0751Hf0 c0751Hf0 = (C0751Hf0) objArr[(i << 3) + i3];
                            c0751Hf0.getClass();
                            EnumC0647Gf0 enumC0647Gf0 = (EnumC0647Gf0) ((C4249fk1) L83.v(c0751Hf0).Q).e(c0751Hf0);
                            if (enumC0647Gf0 == null) {
                                Cf3.e("committing a node that was not updated in the current transaction");
                                throw null;
                            }
                            c0751Hf0.d0 = enumC0647Gf0;
                        }
                        j >>= 8;
                    }
                    if (i2 == 8) {
                        if (i != length) {
                            i++;
                        }
                    }
                } else if (i != length) {
                    i++;
                }
            }
        }
        c4249fk1.a();
        c7416rb.P = false;
        ((C8266uk1) c7416rb.R).h();
    }

    public static boolean j(W30 w30, W30 w31) {
        Re3.f("Fully specified range is not actually fully specified.", w31.b());
        int i = w30.a;
        int i2 = w31.a;
        if (i == 2 && i2 == 1) {
            return false;
        }
        if (i != 2 && i != 0 && i != i2) {
            return false;
        }
        int i3 = w30.b;
        return i3 == 0 || i3 == w31.b;
    }

    public static boolean m(W30 w30, W30 w31, HashSet hashSet) {
        if (hashSet.contains(w31)) {
            return j(w30, w31);
        }
        w30.toString();
        w31.toString();
        return false;
    }

    public static W30 u(W30 w30, LinkedHashSet linkedHashSet, HashSet hashSet) {
        if (w30.a == 1) {
            return null;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            W30 w31 = (W30) it.next();
            Re3.e(w31, "Fully specified DynamicRange cannot be null.");
            Re3.f("Fully specified DynamicRange must have fully defined encoding.", w31.b());
            if (w31.a != 1 && m(w30, w31, hashSet)) {
                return w31;
            }
        }
        return null;
    }

    public static void z(HashSet hashSet, W30 w30, LS1 ls1) {
        Re3.f("Cannot update already-empty constraints.", !hashSet.isEmpty());
        Set setB = ((InterfaceC2727a40) ls1.O).b(w30);
        if (setB.isEmpty()) {
            return;
        }
        HashSet hashSet2 = new HashSet(hashSet);
        hashSet.retainAll(setB);
        if (hashSet.isEmpty()) {
            throw new IllegalArgumentException("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  " + w30 + "\nConstraints:\n  " + TextUtils.join("\n  ", setB) + "\nExisting constraints:\n  " + TextUtils.join("\n  ", hashSet2));
        }
    }

    public void A(InterfaceC7708sf3 interfaceC7708sf3) {
        synchronized (this.R) {
            try {
                if (((ArrayDeque) this.Q) == null) {
                    this.Q = new ArrayDeque();
                }
                ((ArrayDeque) this.Q).add(interfaceC7708sf3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void B(C8795wi3 c8795wi3) {
        InterfaceC7708sf3 interfaceC7708sf3;
        synchronized (this.R) {
            if (((ArrayDeque) this.Q) != null && !this.P) {
                this.P = true;
                while (true) {
                    synchronized (this.R) {
                        try {
                            interfaceC7708sf3 = (InterfaceC7708sf3) ((ArrayDeque) this.Q).poll();
                            if (interfaceC7708sf3 == null) {
                                this.P = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    interfaceC7708sf3.a(c8795wi3);
                }
            }
        }
    }

    @Override // defpackage.InterfaceC1654Px0
    public int a() {
        int height;
        synchronized (this.R) {
            height = ((ImageReader) this.Q).getHeight();
        }
        return height;
    }

    @Override // defpackage.InterfaceC1654Px0
    public int b() {
        int width;
        synchronized (this.R) {
            width = ((ImageReader) this.Q).getWidth();
        }
        return width;
    }

    @Override // defpackage.InterfaceC1654Px0
    public Surface c() {
        Surface surface;
        synchronized (this.R) {
            surface = ((ImageReader) this.Q).getSurface();
        }
        return surface;
    }

    @Override // defpackage.InterfaceC1654Px0
    public void close() {
        synchronized (this.R) {
            ((ImageReader) this.Q).close();
        }
    }

    @Override // defpackage.InterfaceC1906Si0
    public void e(Object obj) {
        int i;
        switch (this.O) {
            case 1:
                ArrayList arrayList = new ArrayList((List) obj);
                if (this.P) {
                    arrayList.removeAll(Collections.singleton(null));
                }
                ((C3229bx) this.Q).b(arrayList);
                ((ScheduledFuture) this.R).cancel(true);
                break;
            default:
                C3338cL2 c3338cL2 = (C3338cL2) this.R;
                if (((InterfaceFutureC7364rO0) this.Q) == c3338cL2.q && (i = c3338cL2.s) != 3) {
                    int i2 = this.P ? 1 : 2;
                    if (i2 != i) {
                        c3338cL2.s = i2;
                        c3338cL2.H().f(i2);
                    }
                    break;
                }
                break;
        }
    }

    public boolean g(long j) {
        Object obj;
        List list = (List) ((YJ1) this.R).P;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (C9221yJ1.a(((BJ1) obj).a, j)) {
                break;
            }
            i++;
        }
        BJ1 bj1 = (BJ1) obj;
        if (bj1 != null) {
            return bj1.h;
        }
        return false;
    }

    @Override // defpackage.InterfaceC1654Px0
    public InterfaceC1446Nx0 h() {
        Image imageAcquireLatestImage;
        synchronized (this.R) {
            try {
                imageAcquireLatestImage = ((ImageReader) this.Q).acquireLatestImage();
            } catch (RuntimeException e) {
                if (!"ImageReaderContext is not initialized".equals(e.getMessage())) {
                    throw e;
                }
                imageAcquireLatestImage = null;
            }
            if (imageAcquireLatestImage == null) {
                return null;
            }
            return new C6881pb(imageAcquireLatestImage);
        }
    }

    public void i(HI0 hi0) {
        if (!hi0.E()) {
            Cf3.d("DepthSortedSet.add called on an unattached node");
            throw null;
        }
        if (this.P) {
            InterfaceC2793aJ0 interfaceC2793aJ0 = (InterfaceC2793aJ0) this.Q;
            Integer num = (Integer) ((Map) interfaceC2793aJ0.getValue()).get(hi0);
            if (num == null) {
                ((Map) interfaceC2793aJ0.getValue()).put(hi0, Integer.valueOf(hi0.Y));
            } else {
                if (num.intValue() != hi0.Y) {
                    Cf3.d("invalid node depth");
                    throw null;
                }
            }
        }
        ((C3582dF2) this.R).add(hi0);
    }

    @Override // defpackage.InterfaceC1654Px0
    public int k() {
        int imageFormat;
        synchronized (this.R) {
            imageFormat = ((ImageReader) this.Q).getImageFormat();
        }
        return imageFormat;
    }

    @Override // defpackage.InterfaceC1654Px0
    public void l() {
        synchronized (this.R) {
            this.P = true;
            ((ImageReader) this.Q).setOnImageAvailableListener(null, null);
        }
    }

    @Override // defpackage.InterfaceC1654Px0
    public void n(final InterfaceC1550Ox0 interfaceC1550Ox0, final Executor executor) {
        synchronized (this.R) {
            this.P = false;
            ((ImageReader) this.Q).setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: qb
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    C7416rb c7416rb = this.a;
                    Executor executor2 = executor;
                    InterfaceC1550Ox0 interfaceC1550Ox1 = interfaceC1550Ox0;
                    synchronized (c7416rb.R) {
                        try {
                            if (!c7416rb.P) {
                                executor2.execute(new M7(2, c7416rb, interfaceC1550Ox1));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }, AbstractC9264yU0.D());
        }
    }

    public boolean o(HI0 hi0) {
        boolean zContains = ((C3582dF2) this.R).contains(hi0);
        if (!this.P || zContains == ((Map) ((InterfaceC2793aJ0) this.Q).getValue()).containsKey(hi0)) {
            return zContains;
        }
        Cf3.d("inconsistency in TreeSet");
        throw null;
    }

    @Override // defpackage.InterfaceC1906Si0
    public void p(Throwable th) {
        switch (this.O) {
            case 1:
                ((C3229bx) this.Q).b(Collections.unmodifiableList(Collections.emptyList()));
                ((ScheduledFuture) this.R).cancel(true);
                break;
            default:
                boolean z = th instanceof CancellationException;
                break;
        }
    }

    @Override // defpackage.InterfaceC1654Px0
    public int q() {
        int maxImages;
        synchronized (this.R) {
            maxImages = ((ImageReader) this.Q).getMaxImages();
        }
        return maxImages;
    }

    @Override // defpackage.InterfaceC1654Px0
    public InterfaceC1446Nx0 r() {
        Image imageAcquireNextImage;
        synchronized (this.R) {
            try {
                imageAcquireNextImage = ((ImageReader) this.Q).acquireNextImage();
            } catch (RuntimeException e) {
                if (!"ImageReaderContext is not initialized".equals(e.getMessage())) {
                    throw e;
                }
                imageAcquireNextImage = null;
            }
            if (imageAcquireNextImage == null) {
                return null;
            }
            return new C6881pb(imageAcquireNextImage);
        }
    }

    public String s() {
        boolean z = this.P;
        String strSubstring = "";
        StringBuilder sb = (StringBuilder) this.Q;
        if (!z && sb.length() != 0) {
            List list = AbstractC7901tO1.a;
            C7633sO1 c7633sO1B = AbstractC7901tO1.b(sb.toString(), true);
            EnumC7365rO1 enumC7365rO1 = c7633sO1B.a;
            if (enumC7365rO1 == null) {
                strSubstring = sb.toString();
            } else {
                int i = c7633sO1B.b;
                if (i < 0) {
                    this.R = new C5911ly1(enumC7365rO1, Integer.valueOf(sb.length()));
                } else {
                    this.R = new C5911ly1(enumC7365rO1, Integer.valueOf(i));
                    strSubstring = sb.substring(i);
                }
            }
        }
        sb.setLength(0);
        this.P = false;
        return strSubstring;
    }

    public String t(String str) {
        if (str.length() == 0) {
            return "";
        }
        if (this.P) {
            return str;
        }
        StringBuilder sb = (StringBuilder) this.Q;
        sb.append(str);
        List list = AbstractC7901tO1.a;
        C7633sO1 c7633sO1B = AbstractC7901tO1.b(sb.toString(), false);
        if (!c7633sO1B.c) {
            return "";
        }
        EnumC7365rO1 enumC7365rO1 = c7633sO1B.a;
        int i = c7633sO1B.b;
        boolean z = enumC7365rO1 == null || i >= 0;
        this.P = z;
        if (!z) {
            return "";
        }
        String string = enumC7365rO1 == null ? sb.toString() : sb.substring(i);
        if (enumC7365rO1 != null) {
            this.R = new C5911ly1(enumC7365rO1, Integer.valueOf(i));
        }
        sb.setLength(0);
        return string;
    }

    public String toString() {
        switch (this.O) {
            case 2:
                return ((C3582dF2) this.R).toString();
            default:
                return super.toString();
        }
    }

    public void v() {
        YX1 yx1 = (YX1) this.Q;
        C6825pN0 c6825pN0F = yx1.f();
        if (c6825pN0F.d != EnumC3344cN0.P) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
        }
        c6825pN0F.a(new C6030mP1(yx1, 0));
        ((U70) this.R).d(c6825pN0F);
        this.P = true;
    }

    public void w(Bundle bundle) {
        if (!this.P) {
            v();
        }
        C6825pN0 c6825pN0F = ((YX1) this.Q).f();
        if (!(!c6825pN0F.d.a(EnumC3344cN0.R))) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + c6825pN0F.d).toString());
        }
        U70 u70 = (U70) this.R;
        if (!u70.a) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).".toString());
        }
        if (!(!u70.b)) {
            throw new IllegalStateException("SavedStateRegistry was already restored.".toString());
        }
        u70.e = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        u70.b = true;
    }

    public void x(Bundle bundle) {
        U70 u70 = (U70) this.R;
        u70.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) u70.e;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        DX1 dx1 = (DX1) u70.d;
        dx1.getClass();
        BX1 bx1 = new BX1(dx1);
        dx1.Q.put(bx1, Boolean.FALSE);
        while (bx1.hasNext()) {
            Map.Entry entry = (Map.Entry) bx1.next();
            bundle2.putBundle((String) entry.getKey(), ((XX1) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public boolean y(HI0 hi0) {
        if (!hi0.E()) {
            Cf3.d("DepthSortedSet.remove called on an unattached node");
            throw null;
        }
        boolean zRemove = ((C3582dF2) this.R).remove(hi0);
        if (this.P) {
            if (!AbstractC2894ag3.b((Integer) ((Map) ((InterfaceC2793aJ0) this.Q).getValue()).remove(hi0), zRemove ? Integer.valueOf(hi0.Y) : null)) {
                Cf3.d("invalid node depth");
                throw null;
            }
        }
        return zRemove;
    }

    public C7416rb(YX1 yx1) {
        this.O = 8;
        this.Q = yx1;
        this.R = new U70();
    }

    public C7416rb(int i) {
        this.O = i;
        switch (i) {
            case 4:
                long[] jArr = BY1.a;
                this.Q = new C4249fk1();
                this.R = new C8266uk1(new InterfaceC0035Ai0[16]);
                break;
            case 7:
                this.Q = new StringBuilder();
                break;
            case 11:
                this.R = new Object();
                break;
            default:
                this.P = false;
                this.Q = AbstractC3969eh3.a(BQ.k0);
                this.R = new C3582dF2(new BT(8));
                break;
        }
    }

    public C7416rb(String str, boolean z, C3449cl0 c3449cl0) {
        this.O = 5;
        this.Q = str;
        this.P = z;
        this.R = c3449cl0;
    }

    public C7416rb(ImageReader imageReader) {
        this.O = 0;
        this.R = new Object();
        this.P = true;
        this.Q = imageReader;
    }

    public C7416rb(C9124xy c9124xy) {
        this.O = 3;
        this.Q = c9124xy;
        this.R = LS1.h(c9124xy);
        int[] iArr = (int[]) c9124xy.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        boolean z = false;
        if (iArr != null) {
            for (int i : iArr) {
                if (i == 18) {
                    z = true;
                    break;
                }
            }
        }
        this.P = z;
    }

    public C7416rb(C3229bx c3229bx, ScheduledFuture scheduledFuture) {
        this.O = 1;
        this.P = false;
        this.Q = c3229bx;
        this.R = scheduledFuture;
    }

    public C7416rb(String str, String str2, boolean z) {
        this.O = 10;
        this.P = z;
        this.Q = str;
        this.R = str2;
    }

    public C7416rb(C3338cL2 c3338cL2, C4031ex c4031ex, boolean z) {
        this.O = 9;
        this.R = c3338cL2;
        this.Q = c4031ex;
        this.P = z;
    }
}
