package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: loaded from: classes.dex */
public final class Q90 {
    public static final O90 m = new O90();
    public static volatile Q90 n;
    public static volatile boolean o;
    public static volatile Q90 p;
    public final Interpreter a;
    public final Interpreter b;
    public final Object c = new Object();
    public final Bitmap d;
    public final int[] e;
    public final ByteBuffer f;
    public final HashMap g;
    public final Bitmap h;
    public final int[] i;
    public final ByteBuffer j;
    public final float[][] k;
    public final Paint l;

    public Q90(Interpreter interpreter, Interpreter interpreter2) {
        this.a = interpreter;
        this.b = interpreter2;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        this.d = Bitmap.createBitmap(640, 640, config);
        this.e = new int[409600];
        this.f = ByteBuffer.allocateDirect(4915200).order(ByteOrder.nativeOrder());
        this.h = Bitmap.createBitmap(112, 112, config);
        this.i = new int[12544];
        this.j = ByteBuffer.allocateDirect(150528).order(ByteOrder.nativeOrder());
        this.k = new float[][]{new float[128]};
        this.l = new Paint(3);
        HashMap map = new HashMap();
        int outputTensorCount = interpreter.getOutputTensorCount();
        for (int i = 0; i < outputTensorCount; i++) {
            map.put(Integer.valueOf(i), ByteBuffer.allocateDirect(this.a.getOutputTensor(i).numElements() * 4).order(ByteOrder.nativeOrder()));
        }
        this.g = map;
    }

    public static final void a(Q90 q90) {
        synchronized (q90.c) {
            try {
                q90.a.close();
            } catch (Throwable unused) {
            }
            try {
                Interpreter interpreter = q90.b;
                if (interpreter != null) {
                    interpreter.close();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x011f  */
    public static ArrayList b(Q90 q90, Bitmap bitmap, List list) {
        EnumC2866ab0 enumC2866ab0;
        Object next;
        EnumC2866ab0 enumC2866ab1;
        Iterator it;
        float fSqrt;
        q90.getClass();
        List<N90> listL0 = AbstractC6552oM.l0(AbstractC6552oM.k0(c(q90, bitmap), new BT(13)), 5);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL0) {
            if (((N90) obj).a() >= 16.0f) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(q90.d(bitmap, (N90) it2.next()));
        }
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (true) {
            boolean zHasNext = it3.hasNext();
            enumC2866ab0 = EnumC2866ab0.Q;
            if (!zHasNext) {
                break;
            }
            float[] fArr = (float[]) it3.next();
            Iterator it4 = list.iterator();
            C3134bb0 c3134bb0 = null;
            float f = -1.0f;
            float f2 = -1.0f;
            while (it4.hasNext()) {
                C3134bb0 c3134bb1 = (C3134bb0) it4.next();
                float fMax = -1.0f;
                for (float[] fArr2 : c3134bb1.d) {
                    if (fArr.length != fArr2.length || fArr.length == 0) {
                        it = it3;
                    } else {
                        double d = 0.0d;
                        int i = 0;
                        double d2 = 0.0d;
                        double d3 = 0.0d;
                        for (int length = fArr.length; i < length; length = length) {
                            float f3 = fArr[i];
                            float f4 = fArr2[i];
                            d2 += (double) (f3 * f4);
                            d += (double) (f3 * f3);
                            d3 += (double) (f4 * f4);
                            i++;
                            it3 = it3;
                        }
                        it = it3;
                        if (d >= 1.0E-12d && d3 >= 1.0E-12d) {
                            fSqrt = (float) (d2 / (Math.sqrt(d3) * Math.sqrt(d)));
                        }
                        fMax = Math.max(fMax, fSqrt);
                        it3 = it;
                    }
                    fSqrt = 0.0f;
                    fMax = Math.max(fMax, fSqrt);
                    it3 = it;
                }
                it3 = it3;
                if (fMax > f) {
                    f2 = f;
                    c3134bb0 = c3134bb1;
                    f = fMax;
                } else if (fMax > f2) {
                    f2 = fMax;
                }
            }
            Iterator it5 = it3;
            if (c3134bb0 == null) {
                enumC2866ab1 = enumC2866ab0;
            } else if (f >= 0.4f && f - f2 >= 0.05f) {
                enumC2866ab1 = EnumC2866ab0.O;
            } else if (f >= 0.33f) {
                enumC2866ab1 = EnumC2866ab0.P;
            } else {
                enumC2866ab1 = enumC2866ab0;
            }
            arrayList3.add(new C3401cb0(enumC2866ab1, enumC2866ab1 == enumC2866ab0 ? null : c3134bb0, f, f2));
            it3 = it5;
        }
        ArrayList arrayList4 = new ArrayList(arrayList3);
        ZB0 zb0E = AbstractC6820pM.e(arrayList4);
        ArrayList arrayList5 = new ArrayList();
        YB0 it6 = zb0E.iterator();
        while (it6.Q) {
            Object next2 = it6.next();
            if (((C3401cb0) arrayList4.get(((Number) next2).intValue())).b != null) {
                arrayList5.add(next2);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList5) {
            String str = ((C3401cb0) arrayList4.get(((Number) obj2).intValue())).b.a;
            Object arrayList6 = linkedHashMap.get(str);
            if (arrayList6 == null) {
                arrayList6 = new ArrayList();
                linkedHashMap.put(str, arrayList6);
            }
            ((List) arrayList6).add(obj2);
        }
        Iterator it7 = linkedHashMap.entrySet().iterator();
        while (it7.hasNext()) {
            List list2 = (List) ((Map.Entry) it7.next()).getValue();
            if (list2.size() >= 2) {
                Iterator it8 = list2.iterator();
                if (it8.hasNext()) {
                    next = it8.next();
                    if (it8.hasNext()) {
                        float f5 = ((C3401cb0) arrayList4.get(((Number) next).intValue())).c;
                        do {
                            Object next3 = it8.next();
                            float f6 = ((C3401cb0) arrayList4.get(((Number) next3).intValue())).c;
                            if (Float.compare(f5, f6) < 0) {
                                next = next3;
                                f5 = f6;
                            }
                        } while (it8.hasNext());
                    }
                } else {
                    next = null;
                }
                Integer num = (Integer) next;
                if (num != null) {
                    int iIntValue = num.intValue();
                    Iterator it9 = list2.iterator();
                    while (it9.hasNext()) {
                        int iIntValue2 = ((Number) it9.next()).intValue();
                        if (iIntValue2 != iIntValue) {
                            arrayList4.set(iIntValue2, C3401cb0.a((C3401cb0) arrayList4.get(iIntValue2), enumC2866ab0, 12));
                        }
                    }
                }
            }
        }
        Map mapK = PU0.k(AbstractC6552oM.w0(arrayList, arrayList4));
        ArrayList arrayList7 = new ArrayList(AbstractC7088qM.r(listL0, 10));
        for (N90 n90 : listL0) {
            C3401cb0 c3401cb0 = (C3401cb0) mapK.get(n90);
            if (c3401cb0 == null) {
                c3401cb0 = new C3401cb0(EnumC2866ab0.R, null, 0.0f, 0.0f);
            }
            arrayList7.add(new P90(n90, c3401cb0));
        }
        return arrayList7;
    }

    public static ArrayList c(Q90 q90, Bitmap bitmap) {
        ArrayList arrayListW;
        float[] fArr;
        List list;
        float[] fArr2;
        int i;
        synchronized (q90.c) {
            try {
                Bitmap bitmapCopy = bitmap.getConfig() == Bitmap.Config.HARDWARE ? bitmap.copy(Bitmap.Config.ARGB_8888, false) : bitmap;
                int iMax = Math.max(bitmapCopy.getWidth(), bitmapCopy.getHeight());
                if (iMax < 1) {
                    iMax = 1;
                }
                float f = 640.0f / iMax;
                Canvas canvas = new Canvas(q90.d);
                canvas.drawColor(-16777216);
                Matrix matrix = new Matrix();
                matrix.setScale(f, f);
                canvas.drawBitmap(bitmapCopy, matrix, q90.l);
                q90.d.getPixels(q90.e, 0, 640, 0, 0, 640, 640);
                q90.f.rewind();
                FloatBuffer floatBufferAsFloatBuffer = q90.f.asFloatBuffer();
                for (int i2 : q90.e) {
                    floatBufferAsFloatBuffer.put(i2 & 255);
                    floatBufferAsFloatBuffer.put((i2 >> 8) & 255);
                    floatBufferAsFloatBuffer.put((i2 >> 16) & 255);
                }
                Iterator it = q90.g.values().iterator();
                while (it.hasNext()) {
                    ((ByteBuffer) it.next()).rewind();
                }
                q90.a.runForMultipleInputsOutputs(new Object[]{q90.f}, q90.g);
                HashMap map = new HashMap();
                for (Map.Entry entry : q90.g.entrySet()) {
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    ByteBuffer byteBuffer = (ByteBuffer) entry.getValue();
                    int[] iArrShape = q90.a.getOutputTensor(iIntValue).shape();
                    int i3 = 1 <= iArrShape.length - 1 ? iArrShape[1] : 0;
                    if (i3 == 400) {
                        i = 32;
                    } else if (i3 == 1600) {
                        i = 16;
                    } else if (i3 == 6400) {
                        i = 8;
                    }
                    float[] fArr3 = new float[byteBuffer.capacity() / 4];
                    byteBuffer.rewind();
                    byteBuffer.asFloatBuffer().get(fArr3);
                    Integer numValueOf = Integer.valueOf(i);
                    Object map2 = map.get(numValueOf);
                    if (map2 == null) {
                        map2 = new HashMap();
                        map.put(numValueOf, map2);
                    }
                    Map map3 = (Map) map2;
                    Integer numValueOf2 = Integer.valueOf(AbstractC0450Ei.G(iArrShape));
                    Object arrayList = map3.get(numValueOf2);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        map3.put(numValueOf2, arrayList);
                    }
                    ((List) arrayList).add(fArr3);
                }
                HashMap map4 = new HashMap();
                for (Map.Entry entry2 : map.entrySet()) {
                    int iIntValue2 = ((Number) entry2.getKey()).intValue();
                    Map map5 = (Map) entry2.getValue();
                    List list2 = (List) map5.get(1);
                    if (list2 != null && list2.size() >= 2) {
                        Integer numValueOf3 = Integer.valueOf(iIntValue2);
                        float[] fArr4 = (float[]) list2.get(0);
                        float[] fArr5 = (float[]) list2.get(1);
                        List list3 = (List) map5.get(4);
                        if (list3 != null && (fArr = (float[]) AbstractC6552oM.K(list3)) != null && (list = (List) map5.get(10)) != null && (fArr2 = (float[]) AbstractC6552oM.K(list)) != null) {
                            map4.put(numValueOf3, new C5799lY2(fArr4, fArr5, fArr, fArr2));
                        }
                    }
                }
                arrayListW = C8770wd3.w(map4, f, 0.6f);
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayListW;
    }

    public final float[] d(Bitmap bitmap, N90 n90) throws Throwable {
        Object obj;
        float[] fArr;
        Object obj2 = this.c;
        synchronized (obj2) {
            try {
                try {
                    if (this.b == null) {
                        throw new IllegalStateException("detector-only engine: no prints".toString());
                    }
                    Bitmap bitmapCopy = bitmap.getConfig() == Bitmap.Config.HARDWARE ? bitmap.copy(Bitmap.Config.ARGB_8888, false) : bitmap;
                    float[] fArr2 = n90.f;
                    float[] fArr3 = T03.a;
                    int length = fArr2.length / 2;
                    double d = 0.0d;
                    double d2 = 0.0d;
                    double d3 = 0.0d;
                    double d4 = 0.0d;
                    for (int i = 0; i < length; i++) {
                        int i2 = i * 2;
                        try {
                            d += (double) fArr2[i2];
                            int i3 = i2 + 1;
                            d2 += (double) fArr2[i3];
                            d3 += (double) fArr3[i2];
                            d4 += (double) fArr3[i3];
                        } catch (Throwable th) {
                            th = th;
                        }
                    }
                    double d5 = length;
                    double d6 = d / d5;
                    double d7 = d2 / d5;
                    double d8 = d3 / d5;
                    double d9 = d4 / d5;
                    int i4 = 0;
                    double d10 = 0.0d;
                    double d11 = 0.0d;
                    double d12 = 0.0d;
                    while (i4 < length) {
                        int i5 = i4 * 2;
                        try {
                            double d13 = ((double) fArr2[i5]) - d6;
                            int i6 = i5 + 1;
                            obj = obj2;
                            double d14 = ((double) fArr2[i6]) - d7;
                            float f = fArr3[i5];
                            Bitmap bitmap2 = bitmapCopy;
                            double d15 = ((double) f) - d8;
                            double d16 = ((double) fArr3[i6]) - d9;
                            d10 = (d14 * d14) + (d13 * d13) + d10;
                            d11 = (d14 * d16) + (d13 * d15) + d11;
                            d12 = ((d13 * d16) - (d14 * d15)) + d12;
                            i4++;
                            fArr2 = fArr2;
                            bitmapCopy = bitmap2;
                            obj2 = obj;
                        } catch (Throwable th2) {
                            th = th2;
                            obj = obj2;
                            throw th;
                        }
                    }
                    obj = obj2;
                    Bitmap bitmap3 = bitmapCopy;
                    if (d10 < 1.0E-9d) {
                        fArr = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
                    } else {
                        double d17 = d11 / d10;
                        double d18 = d12 / d10;
                        double d19 = d8 - ((d17 * d6) - (d18 * d7));
                        double d20 = d9 - ((d7 * d17) + (d6 * d18));
                        float f2 = (float) d17;
                        fArr = new float[]{f2, (float) (-d18), (float) d19, (float) d18, f2, (float) d20};
                    }
                    Canvas canvas = new Canvas(this.h);
                    canvas.drawColor(-16777216);
                    Matrix matrix = new Matrix();
                    matrix.setValues(new float[]{fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], 0.0f, 0.0f, 1.0f});
                    canvas.drawBitmap(bitmap3, matrix, this.l);
                    this.h.getPixels(this.i, 0, 112, 0, 0, 112, 112);
                    float[] fArrE = e(false);
                    float[] fArrE2 = e(true);
                    float[] fArrE3 = I73.e(fArrE);
                    float[] fArrE4 = I73.e(fArrE2);
                    int length2 = fArrE3.length;
                    float[] fArr4 = new float[length2];
                    for (int i7 = 0; i7 < length2; i7++) {
                        fArr4[i7] = fArrE3[i7] + fArrE4[i7];
                    }
                    float[] fArrE5 = I73.e(fArr4);
                    return fArrE5;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
            obj = obj2;
            throw th;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final float[] e(boolean z) {
        ByteBuffer byteBuffer = this.j;
        byteBuffer.rewind();
        FloatBuffer floatBufferAsFloatBuffer = byteBuffer.asFloatBuffer();
        for (int i = 0; i < 112; i++) {
            for (int i2 = 0; i2 < 112; i2++) {
                int i3 = this.i[(i * 112) + (z ? 111 - i2 : i2)];
                floatBufferAsFloatBuffer.put((i3 >> 16) & 255);
                floatBufferAsFloatBuffer.put((i3 >> 8) & 255);
                floatBufferAsFloatBuffer.put(i3 & 255);
            }
        }
        Interpreter interpreter = this.b;
        if (interpreter == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        float[][] fArr = this.k;
        interpreter.run(byteBuffer, fArr);
        float[] fArr2 = fArr[0];
        return Arrays.copyOf(fArr2, fArr2.length);
    }
}
