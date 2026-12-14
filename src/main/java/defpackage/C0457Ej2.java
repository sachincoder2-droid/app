package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Iterator;
import java.util.List;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: renamed from: Ej2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0457Ej2 {
    public static final void a(float[] fArr) {
        C0457Ej2 c0457Ej2 = C0561Fj2.g;
        double d = 0.0d;
        for (float f : fArr) {
            d += (double) (f * f);
        }
        double dSqrt = Math.sqrt(d);
        if (dSqrt < 1.0E-9d) {
            return;
        }
        float f2 = (float) (1.0d / dSqrt);
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            fArr[i] = fArr[i] * f2;
        }
    }

    public static boolean b(Context context, String str) {
        Object nu1;
        Object nu2;
        try {
            context.getAssets().openFd(str).close();
            nu1 = Boolean.TRUE;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (OU1.a(nu1) != null) {
            C0457Ej2 c0457Ej2 = C0561Fj2.g;
            try {
                context.getAssets().open(str).close();
                nu2 = Boolean.TRUE;
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
            Object obj = Boolean.FALSE;
            if (nu2 instanceof NU1) {
                nu2 = obj;
            }
            nu1 = (Boolean) nu2;
        }
        return ((Boolean) nu1).booleanValue();
    }

    public static float d(float[] fArr, float[] fArr2) {
        if (fArr.length == fArr2.length && fArr.length != 0) {
            int length = fArr.length;
            double d = 0.0d;
            double d2 = 0.0d;
            double d3 = 0.0d;
            for (int i = 0; i < length; i++) {
                float f = fArr[i];
                float f2 = fArr2[i];
                d2 += (double) (f * f2);
                d += (double) (f * f);
                d3 += (double) (f2 * f2);
            }
            if (d >= 1.0E-9d && d3 >= 1.0E-9d) {
                return (float) (d2 / (Math.sqrt(d3) * Math.sqrt(d)));
            }
        }
        return 0.0f;
    }

    public static C0561Fj2 e(Context context, String str) {
        if (AbstractC8011tn2.o(str)) {
            str = C0561Fj2.h.a();
        }
        C1185Lj2 c1185Lj2K = k(str);
        if (c1185Lj2K != null) {
            return C0561Fj2.g.h(context, c1185Lj2K);
        }
        return null;
    }

    public static ByteBuffer i(Context context, C1185Lj2 c1185Lj2) throws IOException {
        C2238Vn0 c2238Vn0 = C2238Vn0.a;
        if (C2238Vn0.k(context, c1185Lj2.a())) {
            File file = new File(C2238Vn0.l(context, c1185Lj2.a()), "model.tflite");
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                MappedByteBuffer map = fileInputStream.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, file.length());
                AbstractC8254uh3.a(fileInputStream, null);
                return map;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(fileInputStream, th);
                    throw th2;
                }
            }
        }
        String str = c1185Lj2.a;
        if (!b(context, str)) {
            return null;
        }
        try {
            AssetFileDescriptor assetFileDescriptorOpenFd = context.getAssets().openFd(str);
            try {
                FileInputStream fileInputStream2 = new FileInputStream(assetFileDescriptorOpenFd.getFileDescriptor());
                try {
                    MappedByteBuffer map2 = fileInputStream2.getChannel().map(FileChannel.MapMode.READ_ONLY, assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getDeclaredLength());
                    AbstractC8254uh3.a(fileInputStream2, null);
                    AbstractC8254uh3.a(assetFileDescriptorOpenFd, null);
                    return map2;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        AbstractC8254uh3.a(fileInputStream2, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    AbstractC8254uh3.a(assetFileDescriptorOpenFd, th5);
                    throw th6;
                }
            }
        } catch (FileNotFoundException e) {
            e.getMessage();
            InputStream inputStreamOpen = context.getAssets().open(str);
            try {
                byte[] bArrG = AbstractC9048xf3.g(inputStreamOpen);
                AbstractC8254uh3.a(inputStreamOpen, null);
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(bArrG.length).order(ByteOrder.nativeOrder());
                byteBufferOrder.put(bArrG);
                byteBufferOrder.rewind();
                return byteBufferOrder;
            } catch (Throwable th7) {
                try {
                    throw th7;
                } catch (Throwable th8) {
                    AbstractC8254uh3.a(inputStreamOpen, th7);
                    throw th8;
                }
            }
        }
    }

    public static C1185Lj2 j(Context context) {
        C1185Lj2 c1185Lj2K = k(AbstractC5277jb3.a(context));
        return c1185Lj2K == null ? C0561Fj2.i : c1185Lj2K;
    }

    public static C1185Lj2 k(String str) {
        Object next;
        Iterator it = C0561Fj2.k.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((C1185Lj2) next).a().equals(str)) {
                return (C1185Lj2) next;
            }
        }
        next = null;
        return (C1185Lj2) next;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final synchronized int c(Context context, C1185Lj2 c1185Lj2) {
        int i;
        if (C0561Fj2.o.contains(c1185Lj2.a())) {
            i = 3;
        } else if (C0561Fj2.n.containsKey(c1185Lj2.a())) {
            i = 1;
        } else {
            C2238Vn0 c2238Vn0 = C2238Vn0.a;
            if (C2238Vn0.k(context, c1185Lj2.a()) || b(context, c1185Lj2.a)) {
                i = 1;
            } else {
                i = 2;
            }
        }
        return i;
    }

    public final void f(String str) {
        C0561Fj2 c0561Fj2;
        synchronized (this) {
            C0561Fj2.o.remove(str);
            c0561Fj2 = (C0561Fj2) C0561Fj2.n.remove(str);
        }
        if (c0561Fj2 != null) {
            synchronized (c0561Fj2.e) {
                if (c0561Fj2.f) {
                    return;
                }
                c0561Fj2.f = true;
                try {
                    c0561Fj2.a.close();
                } catch (Throwable unused) {
                }
            }
        }
    }

    public final C0561Fj2 g(Context context) {
        Object next;
        C1185Lj2 c1185Lj2J = j(context);
        C0561Fj2 c0561Fj2H = h(context, c1185Lj2J);
        if (c0561Fj2H != null) {
            return c0561Fj2H;
        }
        Iterator it = C0561Fj2.j.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            C1185Lj2 c1185Lj2 = (C1185Lj2) next;
            if (!AbstractC2894ag3.b(c1185Lj2, c1185Lj2J) && C0561Fj2.g.c(context, c1185Lj2) == 1) {
                break;
            }
        }
        C1185Lj2 c1185Lj3 = (C1185Lj2) next;
        if (c1185Lj3 != null) {
            return C0561Fj2.g.h(context, c1185Lj3);
        }
        return null;
    }

    public final synchronized C0561Fj2 h(Context context, C1185Lj2 c1185Lj2) {
        C0561Fj2 c0561Fj2 = (C0561Fj2) C0561Fj2.n.get(c1185Lj2.a());
        if (c0561Fj2 != null) {
            return c0561Fj2;
        }
        C0561Fj2 c0561Fj3 = null;
        if (C0561Fj2.o.contains(c1185Lj2.a())) {
            return null;
        }
        C2215Vh1 c2215Vh1 = C2215Vh1.a;
        if (!c2215Vh1.f()) {
            return null;
        }
        try {
            ByteBuffer byteBufferI = i(context, c1185Lj2);
            if (byteBufferI == null) {
                c1185Lj2.a();
                return null;
            }
            Interpreter interpreter = new Interpreter(byteBufferI, c2215Vh1.d(4));
            int[] iArrShape = interpreter.getInputTensor(0).shape();
            int[] iArrShape2 = interpreter.getOutputTensor(0).shape();
            C0665Gj2 c0665Gj2A = AbstractC6731p13.a(c1185Lj2, iArrShape);
            if (c0665Gj2A == null) {
                try {
                    interpreter.close();
                } catch (Throwable unused) {
                }
                String strA = c1185Lj2.a();
                List listP = AbstractC0450Ei.P(iArrShape);
                int i = c1185Lj2.e;
                throw new IllegalStateException(strA + ": input " + listP + " is not what its spec (" + AbstractC2868ab2.k(i) + ", " + c1185Lj2.f + " frames) expects");
            }
            int iG = AbstractC0450Ei.G(iArrShape2);
            String strA2 = c1185Lj2.a();
            List listP2 = AbstractC0450Ei.P(iArrShape);
            List listP3 = AbstractC0450Ei.P(iArrShape2);
            listP2.toString();
            listP3.toString();
            c0665Gj2A.toString();
            try {
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("GUARDIAN model " + strA2 + " loaded in=" + AbstractC0450Ei.P(iArrShape));
            } catch (Throwable unused2) {
            }
            C0561Fj2 c0561Fj4 = new C0561Fj2(interpreter, c0665Gj2A, iG, strA2);
            C0561Fj2.n.put(strA2, c0561Fj4);
            c0561Fj3 = c0561Fj4;
            return c0561Fj3;
        } catch (Throwable th) {
            try {
                File file2 = AbstractC3806e6.a;
                String strA3 = c1185Lj2.a();
                String simpleName = th.getClass().getSimpleName();
                String message = th.getMessage();
                AbstractC3806e6.c("GUARDIAN model " + strA3 + " load failed " + simpleName + ": " + (message != null ? AbstractC5868ln2.p0(120, message) : null));
            } catch (Throwable unused3) {
            }
            C0561Fj2.o.add(c1185Lj2.a());
        }
    }
}
