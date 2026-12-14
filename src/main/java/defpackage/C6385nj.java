package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Range;
import java.util.HashMap;
import java.util.List;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: renamed from: nj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6385nj implements InterfaceC8015to2 {
    public int O;
    public int P;
    public Object Q;
    public Object R;
    public Object S;

    public C6385nj(Interpreter interpreter) {
        int i;
        this.Q = interpreter;
        int[] iArrShapeSignature = interpreter.getInputTensor(0).shapeSignature();
        if (iArrShapeSignature.length == 1 && iArrShapeSignature[0] != 15600) {
            interpreter.resizeInput(0, new int[]{15600});
        }
        interpreter.allocateTensors();
        int outputTensorCount = interpreter.getOutputTensorCount();
        int i2 = 0;
        while (true) {
            i = -1;
            if (i2 >= outputTensorCount) {
                i2 = -1;
                break;
            }
            int[] iArrShape = ((Interpreter) this.Q).getOutputTensor(i2).shape();
            if ((!(iArrShape.length == 0)) && iArrShape[iArrShape.length - 1] == 521) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("no 521-class output".toString());
        }
        this.O = i2;
        int i3 = ((Interpreter) this.Q).getOutputTensor(i2).shape()[0];
        float[][] fArr = new float[i3][];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr[i4] = new float[521];
        }
        this.R = fArr;
        int outputTensorCount2 = ((Interpreter) this.Q).getOutputTensorCount();
        for (int i5 = 0; i5 < outputTensorCount2; i5++) {
            int[] iArrShape2 = ((Interpreter) this.Q).getOutputTensor(i5).shape();
            if (iArrShape2.length == 2 && iArrShape2[0] == 1 && iArrShape2[1] == 1024) {
                i = i5;
                break;
            }
        }
        this.P = i;
        this.S = new float[][]{new float[i >= 0 ? 1024 : 0]};
    }

    public static String d(C1678Qd0 c1678Qd0) {
        c1678Qd0.a();
        C3149be0 c3149be0 = c1678Qd0.c;
        String str = c3149be0.e;
        if (str != null) {
            return str;
        }
        c1678Qd0.a();
        String str2 = c3149be0.b;
        if (!str2.startsWith("1:")) {
            return str2;
        }
        String[] strArrSplit = str2.split(":");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            return null;
        }
        return str3;
    }

    public int a(int i) {
        int i2 = this.O + 1;
        int[] iArr = (int[]) this.Q;
        int length = iArr.length;
        if (i2 > length) {
            int i3 = length * 2;
            int[] iArr2 = new int[i3];
            int[] iArr3 = new int[i3];
            AbstractC0450Ei.o(0, 0, 14, iArr, iArr2);
            AbstractC0450Ei.o(0, 0, 14, (int[]) this.R, iArr3);
            this.Q = iArr2;
            this.R = iArr3;
        }
        int i4 = this.O;
        this.O = i4 + 1;
        int length2 = ((int[]) this.S).length;
        if (this.P >= length2) {
            int i5 = length2 * 2;
            int[] iArr4 = new int[i5];
            int i6 = 0;
            while (i6 < i5) {
                int i7 = i6 + 1;
                iArr4[i6] = i7;
                i6 = i7;
            }
            AbstractC0450Ei.o(0, 0, 14, (int[]) this.S, iArr4);
            this.S = iArr4;
        }
        int i8 = this.P;
        int[] iArr5 = (int[]) this.S;
        this.P = iArr5[i8];
        int[] iArr6 = (int[]) this.Q;
        iArr6[i4] = i;
        ((int[]) this.R)[i4] = i8;
        iArr5[i8] = i4;
        int i9 = iArr6[i4];
        while (i4 > 0) {
            int i10 = ((i4 + 1) >> 1) - 1;
            if (iArr6[i10] <= i9) {
                break;
            }
            g(i10, i4);
            i4 = i10;
        }
        return i8;
    }

    public synchronized void b() {
        ((C8791wi) this.Q).clear();
        this.P = 0;
        this.R = null;
        this.S = null;
    }

    public synchronized String c() {
        try {
            if (((String) this.Q) == null) {
                f();
            }
        } catch (Throwable th) {
            throw th;
        }
        return (String) this.Q;
    }

    public boolean e() {
        int i;
        synchronized (this) {
            i = this.P;
            if (i == 0) {
                PackageManager packageManager = ((Context) this.R).getPackageManager();
                if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
                    i = 0;
                } else {
                    Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
                    intent.setPackage("com.google.android.gms");
                    List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
                    if (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.size() <= 0) {
                        this.P = 2;
                    } else {
                        this.P = 2;
                    }
                    i = 2;
                }
            }
        }
        return i != 0;
    }

    public synchronized void f() {
        PackageInfo packageInfo;
        try {
            packageInfo = ((Context) this.R).getPackageManager().getPackageInfo(((Context) this.R).getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e) {
            e.toString();
            packageInfo = null;
        }
        if (packageInfo != null) {
            this.Q = Integer.toString(packageInfo.versionCode);
            this.S = packageInfo.versionName;
        }
    }

    public void g(int i, int i2) {
        int[] iArr = (int[]) this.Q;
        int[] iArr2 = (int[]) this.R;
        int[] iArr3 = (int[]) this.S;
        int i3 = iArr[i];
        iArr[i] = iArr[i2];
        iArr[i2] = i3;
        int i4 = iArr2[i];
        iArr2[i] = iArr2[i2];
        iArr2[i2] = i4;
        iArr3[iArr2[i]] = i;
        iArr3[iArr2[i2]] = i2;
    }

    @Override // defpackage.InterfaceC8015to2, defpackage.KM1
    public Object get() {
        Range range = ((C7464rl) this.R).a;
        C7197ql c7197ql = (C7197ql) this.S;
        int iC = Wb3.c(156000, c7197ql.c, 2, c7197ql.b, 48000, range);
        C5561kf c5561kf = new C5561kf();
        c5561kf.c = -1;
        String str = (String) this.Q;
        if (str == null) {
            throw new NullPointerException("Null mimeType");
        }
        c5561kf.b = str;
        c5561kf.c = Integer.valueOf(this.O);
        int i = this.P;
        if (i == 0) {
            throw new NullPointerException("Null inputTimebase");
        }
        c5561kf.a = i;
        c5561kf.f = Integer.valueOf(c7197ql.c);
        c5561kf.e = Integer.valueOf(c7197ql.b);
        c5561kf.d = Integer.valueOf(iC);
        return c5561kf.j();
    }

    public C7485rq0 h(long j, float[] fArr) {
        float fExp;
        int i;
        HashMap map = new HashMap();
        map.put(Integer.valueOf(this.O), (float[][]) this.R);
        C6388nj2 c6388nj2 = C6388nj2.a;
        C6269nI0 c6269nI0 = C6388nj2.g;
        if (c6269nI0 != null && (i = this.P) >= 0) {
            map.put(Integer.valueOf(i), (float[][]) this.S);
        }
        ((Interpreter) this.Q).runForMultipleInputsOutputs(new Object[]{fArr}, map);
        float[] fArr2 = ((float[][]) this.R)[0];
        int[] iArr = C6388nj2.b;
        float f = 0.0f;
        for (int i2 = 0; i2 < 6; i2++) {
            float f2 = fArr2[iArr[i2]];
            if (f2 > f) {
                f = f2;
            }
        }
        if (c6269nI0 == null || this.P < 0) {
            fExp = Float.NaN;
        } else {
            float[] fArr3 = ((float[][]) this.S)[0];
            int length = fArr3.length;
            int i3 = c6269nI0.a;
            if (length < i3) {
                throw new IllegalArgumentException(AbstractC1258Mc0.h(fArr3.length, i3, "embedding of ", ", head of ").toString());
            }
            double d = c6269nI0.f;
            for (int i4 = 0; i4 < i3; i4++) {
                d += ((double) c6269nI0.e[i4]) * ((double) fArr3[i4]);
            }
            fExp = (float) (1.0d / (Math.exp(-AbstractC9316yf3.g(d, -30.0d, 30.0d)) + 1.0d));
        }
        float f3 = fExp;
        int[] iArr2 = C6388nj2.c;
        float f4 = 0.0f;
        for (int i5 = 0; i5 < 4; i5++) {
            float f5 = fArr2[iArr2[i5]];
            if (f5 > f4) {
                f4 = f5;
            }
        }
        double d2 = 0.0d;
        for (float f6 : fArr) {
            d2 += (double) (f6 * f6);
        }
        return new C7485rq0(f, f4, fArr2[0], (float) (Math.log10((d2 / ((double) fArr.length)) + 1.0E-12d) * 10.0d), f3, j);
    }
}
