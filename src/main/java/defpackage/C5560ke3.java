package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.Image;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;

/* JADX INFO: renamed from: ke3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C5560ke3 implements Oc3 {
    public static final C4063f33 h;
    public boolean a;
    public boolean b;
    public boolean c;
    public final Context d;
    public final C2137Uo e;
    public final Ei3 f;
    public Zi3 g;

    static {
        C8075u23 c8075u23 = AbstractC9415z23.P;
        Object[] objArr = {"com.google.android.gms.vision.barcode", "com.google.android.gms.tflite_dynamite"};
        AbstractC4237fh3.c(objArr, 2);
        h = new C4063f33(objArr, 2);
    }

    public C5560ke3(Context context, C2137Uo c2137Uo, Ei3 ei3) {
        this.d = context;
        this.e = c2137Uo;
        this.f = ei3;
    }

    @Override // defpackage.Oc3
    public final ArrayList a(NA0 na0) throws Throwable {
        BinderC9626zp1 binderC9626zp1;
        if (this.g == null) {
            c();
        }
        Zi3 zi3 = this.g;
        Je3.h(zi3);
        if (!this.a) {
            try {
                zi3.g(zi3.c(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new C5038ih1("Failed to init barcode scanner.", e);
            }
        }
        int rowStride = na0.c;
        if (na0.f == 35) {
            Image.Plane[] planeArrA = na0.a();
            Je3.h(planeArrA);
            rowStride = planeArrA[0].getRowStride();
        }
        int i = na0.f;
        int i2 = na0.d;
        int iB = AbstractC2734a52.b(na0.e);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i3 = na0.f;
        if (i3 != -1) {
            if (i3 != 17) {
                if (i3 == 35) {
                    binderC9626zp1 = new BinderC9626zp1(na0.b != null ? (Image) na0.b.P : null);
                } else if (i3 != 842094169) {
                    throw new C5038ih1(AbstractC6494o8.j("Unsupported image format: ", na0.f), 3);
                }
            }
            Je3.h(null);
            throw null;
        }
        Bitmap bitmap = na0.a;
        Je3.h(bitmap);
        binderC9626zp1 = new BinderC9626zp1(bitmap);
        try {
            Parcel parcelC = zi3.c();
            int i4 = N13.a;
            parcelC.writeStrongBinder(binderC9626zp1);
            parcelC.writeInt(1);
            int i5 = AbstractC3167bh3.i(parcelC, 20293);
            AbstractC3167bh3.m(parcelC, 1, 4);
            parcelC.writeInt(i);
            AbstractC3167bh3.m(parcelC, 2, 4);
            parcelC.writeInt(rowStride);
            AbstractC3167bh3.m(parcelC, 3, 4);
            parcelC.writeInt(i2);
            AbstractC3167bh3.m(parcelC, 4, 4);
            parcelC.writeInt(iB);
            AbstractC3167bh3.m(parcelC, 5, 8);
            parcelC.writeLong(jElapsedRealtime);
            AbstractC3167bh3.k(parcelC, i5);
            Parcel parcelF = zi3.f(parcelC, 3);
            ArrayList arrayListCreateTypedArrayList = parcelF.createTypedArrayList(Yi3.CREATOR);
            parcelF.recycle();
            ArrayList arrayList = new ArrayList();
            Iterator it = arrayListCreateTypedArrayList.iterator();
            while (it.hasNext()) {
                arrayList.add(new C1929So(new RF0((Yi3) it.next(), 24)));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new C5038ih1("Failed to run barcode scanner.", e2);
        }
    }

    @Override // defpackage.Oc3
    public final void b() {
        Zi3 zi3 = this.g;
        if (zi3 != null) {
            try {
                zi3.g(zi3.c(), 2);
            } catch (RemoteException unused) {
            }
            this.g = null;
            this.a = false;
        }
    }

    @Override // defpackage.Oc3
    public final boolean c() throws Throwable {
        boolean z = false;
        if (this.g != null) {
            return this.b;
        }
        Context context = this.d;
        boolean z2 = C4869i40.a(context, ModuleDescriptor.MODULE_ID) > 0;
        Ei3 ei3 = this.f;
        if (z2) {
            this.b = true;
            try {
                this.g = d(C4869i40.c, ModuleDescriptor.MODULE_ID, "com.google.mlkit.vision.barcode.bundled.internal.ThickBarcodeScannerCreator");
            } catch (RemoteException e) {
                throw new C5038ih1("Failed to create thick barcode scanner.", e);
            } catch (C4065f40 e2) {
                throw new C5038ih1("Failed to load the bundled barcode module.", e2);
            }
        } else {
            this.b = false;
            C7958tc0[] c7958tc0Arr = AbstractC6435nv1.a;
            C0155Bm0.b.getClass();
            int iA = C0155Bm0.a(context);
            C4063f33 c4063f33 = h;
            if (iA >= 221500000) {
                try {
                    C8795wi3 c8795wi3C = new C3929eZ2(context, C3929eZ2.j, InterfaceC2405Xd.a, C9345ym0.b).c(new C5292je3(AbstractC6435nv1.b(AbstractC6435nv1.d, c4063f33), 1));
                    GD0 gd0 = new GD0(19);
                    c8795wi3C.getClass();
                    c8795wi3C.b(AbstractC2376Wv2.a, gd0);
                    z = ((C5043ii1) W83.d(c8795wi3C)).O;
                } catch (C4065f40 | InterruptedException | ExecutionException unused) {
                }
            } else {
                C8075u23 c8075u23ListIterator = c4063f33.listIterator(0);
                while (c8075u23ListIterator.hasNext()) {
                    C4869i40.c(context, C4869i40.b, (String) c8075u23ListIterator.next());
                }
                z = true;
            }
            if (!z) {
                if (!this.c) {
                    Object[] objArr = {"barcode", "tflite_dynamite"};
                    AbstractC4237fh3.c(objArr, 2);
                    AbstractC6435nv1.a(context, new C4063f33(objArr, 2));
                    this.c = true;
                }
                I03.b(ei3, Uf3.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new C5038ih1("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            try {
                this.g = d(C4869i40.b, "com.google.android.gms.vision.barcode", "com.google.android.gms.vision.barcode.mlkit.BarcodeScannerCreator");
            } catch (RemoteException | C4065f40 e3) {
                I03.b(ei3, Uf3.OPTIONAL_MODULE_INIT_ERROR);
                throw new C5038ih1("Failed to create thin barcode scanner.", e3);
            }
        }
        I03.b(ei3, Uf3.NO_ERROR);
        return this.b;
    }

    public final Zi3 d(InterfaceC4601h40 interfaceC4601h40, String str, String str2) {
        IInterface aj3Var;
        Context context = this.d;
        IBinder iBinderB = C4869i40.c(context, interfaceC4601h40, str).b(str2);
        int i = bj3.b;
        Zi3 zi3 = null;
        if (iBinderB == null) {
            aj3Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
            aj3Var = iInterfaceQueryLocalInterface instanceof cj3 ? (cj3) iInterfaceQueryLocalInterface : new aj3(iBinderB, "com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator", 2);
        }
        BinderC9626zp1 binderC9626zp1 = new BinderC9626zp1(context);
        this.e.getClass();
        aj3 aj3Var2 = (aj3) aj3Var;
        Parcel parcelC = aj3Var2.c();
        int i2 = N13.a;
        parcelC.writeStrongBinder(binderC9626zp1);
        parcelC.writeInt(1);
        int i3 = AbstractC3167bh3.i(parcelC, 20293);
        AbstractC3167bh3.m(parcelC, 1, 4);
        parcelC.writeInt(0);
        AbstractC3167bh3.m(parcelC, 2, 4);
        parcelC.writeInt(0);
        AbstractC3167bh3.k(parcelC, i3);
        Parcel parcelF = aj3Var2.f(parcelC, 1);
        IBinder strongBinder = parcelF.readStrongBinder();
        if (strongBinder != null) {
            IInterface iInterfaceQueryLocalInterface2 = strongBinder.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
            zi3 = iInterfaceQueryLocalInterface2 instanceof Zi3 ? (Zi3) iInterfaceQueryLocalInterface2 : new Zi3(strongBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScanner", 2);
        }
        parcelF.recycle();
        return zi3;
    }
}
