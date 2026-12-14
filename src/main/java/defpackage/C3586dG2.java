package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: dG2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3586dG2 extends AbstractC7158qc3 {
    public static Class h = null;
    public static Constructor i = null;
    public static Method j = null;
    public static Method k = null;
    public static boolean l = false;
    public final Class a;
    public final Constructor b;
    public final Method c;
    public final Method d;
    public final Method e;
    public final Method f;
    public final Method g;

    public C3586dG2() throws NoSuchMethodException {
        Method methodW;
        Constructor<?> constructor;
        Method methodV;
        Method method;
        Method method2;
        Method method3;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            methodV = v(cls2);
            Class cls3 = Integer.TYPE;
            method = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method2 = cls2.getMethod("freeze", null);
            method3 = cls2.getMethod("abortCreation", null);
            methodW = w(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            methodW = null;
            constructor = null;
            methodV = null;
            method = null;
            method2 = null;
            method3 = null;
        }
        this.a = cls;
        this.b = constructor;
        this.c = methodV;
        this.d = method;
        this.e = method2;
        this.f = method3;
        this.g = methodW;
    }

    public static boolean p(Object obj, String str, int i2, boolean z) throws NoSuchMethodException {
        t();
        try {
            return ((Boolean) j.invoke(obj, str, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    public static void t() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (l) {
            return;
        }
        l = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            method = null;
            cls = null;
            method2 = null;
        }
        i = constructor;
        h = cls;
        j = method2;
        k = method;
    }

    public static Method v(Class cls) {
        Class cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    @Override // defpackage.AbstractC7158qc3
    public final Typeface f(Context context, C0755Hg0 c0755Hg0, Resources resources, int i2) {
        if (this.c == null) {
            return r(context, c0755Hg0, resources, i2);
        }
        Object objU = u();
        if (objU == null) {
            return null;
        }
        for (C0859Ig0 c0859Ig0 : c0755Hg0.a) {
            if (!o(context, objU, c0859Ig0.a, c0859Ig0.e, c0859Ig0.b, c0859Ig0.c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(c0859Ig0.d))) {
                n(objU);
                return null;
            }
        }
        if (s(objU)) {
            return q(objU);
        }
        return null;
    }

    @Override // defpackage.AbstractC7158qc3
    public final Typeface g(Context context, C2002Tg0[] c2002Tg0Arr, int i2) {
        Typeface typefaceQ;
        boolean zBooleanValue;
        if (c2002Tg0Arr.length < 1) {
            return null;
        }
        if (this.c == null) {
            C2002Tg0 c2002Tg0I = i(c2002Tg0Arr, i2);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(c2002Tg0I.a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(c2002Tg0I.c).setItalic(c2002Tg0I.d).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } catch (Throwable th) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException unused) {
                return null;
            }
        }
        HashMap map = new HashMap();
        for (C2002Tg0 c2002Tg0 : c2002Tg0Arr) {
            if (c2002Tg0.e == 0) {
                Uri uri = c2002Tg0.a;
                if (!map.containsKey(uri)) {
                    map.put(uri, AbstractC7693sc3.f(context, uri));
                }
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        Object objU = u();
        if (objU == null) {
            return null;
        }
        int length = c2002Tg0Arr.length;
        int i3 = 0;
        boolean z = false;
        while (i3 < length) {
            C2002Tg0 c2002Tg1 = c2002Tg0Arr[i3];
            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(c2002Tg1.a);
            if (byteBuffer != null) {
                try {
                    zBooleanValue = ((Boolean) this.d.invoke(objU, byteBuffer, Integer.valueOf(c2002Tg1.b), null, Integer.valueOf(c2002Tg1.c), Integer.valueOf(c2002Tg1.d ? 1 : 0))).booleanValue();
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                    zBooleanValue = false;
                }
                if (!zBooleanValue) {
                    n(objU);
                    return null;
                }
                z = true;
            }
            i3++;
            z = z;
        }
        if (!z) {
            n(objU);
            return null;
        }
        if (s(objU) && (typefaceQ = q(objU)) != null) {
            return Typeface.create(typefaceQ, i2);
        }
        return null;
    }

    @Override // defpackage.AbstractC7158qc3
    public final Typeface h(Context context, Resources resources, int i2, String str, int i3) {
        if (this.c == null) {
            return super.h(context, resources, i2, str, i3);
        }
        Object objU = u();
        if (objU == null) {
            return null;
        }
        if (!o(context, objU, str, 0, -1, -1, null)) {
            n(objU);
            return null;
        }
        if (s(objU)) {
            return q(objU);
        }
        return null;
    }

    public final void n(Object obj) {
        try {
            this.f.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public final boolean o(Context context, Object obj, String str, int i2, int i3, int i4, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.c.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface q(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.a, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.g.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final Typeface r(Context context, C0755Hg0 c0755Hg0, Resources resources, int i2) throws NoSuchMethodException {
        t();
        try {
            Object objNewInstance = i.newInstance(null);
            for (C0859Ig0 c0859Ig0 : c0755Hg0.a) {
                File fileE = AbstractC7693sc3.e(context);
                if (fileE == null) {
                    return null;
                }
                try {
                    if (!AbstractC7693sc3.c(fileE, resources, c0859Ig0.f)) {
                        return null;
                    }
                    if (!p(objNewInstance, fileE.getPath(), c0859Ig0.b, c0859Ig0.c)) {
                        return null;
                    }
                    fileE.delete();
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    fileE.delete();
                }
            }
            t();
            try {
                Object objNewInstance2 = Array.newInstance((Class<?>) h, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) k.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    public final boolean s(Object obj) {
        try {
            return ((Boolean) this.e.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final Object u() {
        try {
            return this.b.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public Method w(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
