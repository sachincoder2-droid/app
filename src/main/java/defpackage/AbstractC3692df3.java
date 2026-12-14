package defpackage;

import android.graphics.Bitmap;
import android.media.Image;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: df3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3692df3 {
    public static final void a(InterfaceC3170bi1 interfaceC3170bi1, X8 x8, boolean z, JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        X8 x9;
        boolean z2;
        c7639sQ.d0(1781813501);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 432;
        if ((i & 3072) == 0) {
            i3 |= c7639sQ.i(jn) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
            x9 = x8;
            z2 = z;
        } else {
            C1413Np c1413Np = C8289uq0.O;
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, false);
            boolean zG = ((i3 & 7168) == 2048) | c7639sQ.g(interfaceC2611Zc1E);
            Object objQ = c7639sQ.Q();
            if (zG || objQ == C6300nQ.a) {
                objQ = new S8(4, interfaceC2611Zc1E, jn);
                c7639sQ.l0(objQ);
            }
            AbstractC3548d73.a(interfaceC3170bi1, (InterfaceC0555Fi0) objQ, c7639sQ, i3 & 14, 0);
            x9 = c1413Np;
            z2 = false;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C9173y8((Object) interfaceC3170bi1, (Object) x9, z2, (InterfaceC0347Di0) jn, i, 2);
        }
    }

    public static ByteBuffer b(NA0 na0) throws C5038ih1 {
        int i = na0.f;
        int i2 = 0;
        if (i != -1) {
            if (i == 17) {
                Je3.h(null);
                throw null;
            }
            if (i != 35) {
                if (i != 842094169) {
                    throw new C5038ih1("Unsupported image format", 13);
                }
                Je3.h(null);
                throw null;
            }
            Image.Plane[] planeArrA = na0.a();
            Je3.h(planeArrA);
            int i3 = na0.c;
            int i4 = na0.d;
            int i5 = i3 * i4;
            int i6 = i5 / 4;
            byte[] bArr = new byte[i6 + i6 + i5];
            ByteBuffer buffer = planeArrA[1].getBuffer();
            ByteBuffer buffer2 = planeArrA[2].getBuffer();
            int iPosition = buffer2.position();
            int iLimit = buffer.limit();
            buffer2.position(iPosition + 1);
            buffer.limit(iLimit - 1);
            int i7 = (i5 + i5) / 4;
            boolean z = buffer2.remaining() == i7 + (-2) && buffer2.compareTo(buffer) == 0;
            buffer2.position(iPosition);
            buffer.limit(iLimit);
            if (z) {
                planeArrA[0].getBuffer().get(bArr, 0, i5);
                ByteBuffer buffer3 = planeArrA[1].getBuffer();
                planeArrA[2].getBuffer().get(bArr, i5, 1);
                buffer3.get(bArr, i5 + 1, i7 - 1);
            } else {
                e(planeArrA[0], i3, i4, bArr, 0, 1);
                e(planeArrA[1], i3, i4, bArr, i5 + 1, 2);
                e(planeArrA[2], i3, i4, bArr, i5, 2);
            }
            return ByteBuffer.wrap(bArr);
        }
        Bitmap bitmapCopy = na0.a;
        Je3.h(bitmapCopy);
        if (bitmapCopy.getConfig() == Bitmap.Config.HARDWARE) {
            bitmapCopy = bitmapCopy.copy(Bitmap.Config.ARGB_8888, bitmapCopy.isMutable());
        }
        Bitmap bitmap = bitmapCopy;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i8 = width * height;
        int[] iArr = new int[i8];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int iCeil = (int) Math.ceil(((double) height) / 2.0d);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(((iCeil + iCeil) * ((int) Math.ceil(((double) width) / 2.0d))) + i8);
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i9 < height) {
            int i12 = i2;
            while (i12 < width) {
                int i13 = iArr[i11];
                int i14 = i13 >> 16;
                int i15 = i13 >> 8;
                int i16 = i13 & 255;
                int i17 = i10 + 1;
                int i18 = i14 & 255;
                int i19 = i15 & 255;
                byteBufferAllocateDirect.put(i10, (byte) Math.min(255, ((((i16 * 25) + ((i19 * 129) + (i18 * 66))) + 128) >> 8) + 16));
                if (i9 % 2 == 0 && i11 % 2 == 0) {
                    int i20 = ((((i18 * 112) - (i19 * 94)) - (i16 * 18)) + 128) >> 8;
                    int i21 = (((((i18 * (-38)) - (i19 * 74)) + (i16 * 112)) + 128) >> 8) + 128;
                    int i22 = i8 + 1;
                    byteBufferAllocateDirect.put(i8, (byte) Math.min(255, i20 + 128));
                    i8 += 2;
                    byteBufferAllocateDirect.put(i22, (byte) Math.min(255, i21));
                }
                i11++;
                i12++;
                i10 = i17;
            }
            i9++;
            i2 = 0;
        }
        return byteBufferAllocateDirect;
    }

    public static boolean c(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            HashMap map = new HashMap(jSONObject.length());
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.optString(next, ""));
            }
            return AbstractC6822pM1.b(map);
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0067  */
    public static LJ2 d(LJ2 lj2, LJ2 lj3) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(lj2.a.a);
        for (Map.Entry entry : lj3.a.a.entrySet()) {
            String str = (String) entry.getKey();
            CL1 cl1A = (CL1) entry.getValue();
            CL1 cl1 = (CL1) linkedHashMap.get(str);
            if (cl1 != null) {
                long j = cl1A.e;
                long j2 = cl1.e;
                if (j > j2) {
                    String str2 = cl1A.b;
                    String str3 = cl1.b;
                    if (AbstractC8011tn2.n(str2, str3)) {
                        cl1A = cl1;
                    } else {
                        cl1A = CL1.a(cl1A, 0L, AbstractC6552oM.l0(AbstractC6552oM.c0(cl1.f, Collections.singletonList(new DL1(str3, cl1.c, j2))), 5), 31);
                    }
                } else {
                    cl1A = cl1;
                }
            }
            linkedHashMap.put(str, cl1A);
        }
        HashSet hashSet = new HashSet();
        List list = lj2.b;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(Long.valueOf(((JJ2) it.next()).a));
        }
        HashSet hashSet2 = new HashSet();
        List list2 = lj2.c;
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            hashSet2.add(Long.valueOf(((IJ2) it2.next()).a));
        }
        HashSet hashSet3 = new HashSet();
        List list3 = lj2.d;
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            hashSet3.add(Long.valueOf(((KJ2) it3.next()).a));
        }
        BL1 bl1 = new BL1(linkedHashMap);
        ArrayList arrayList = new ArrayList();
        for (Object obj : lj3.b) {
            if (!hashSet.contains(Long.valueOf(((JJ2) obj).a))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            arrayList2.add(JJ2.a((JJ2) it4.next(), "", 0, 247));
        }
        ArrayList arrayListC0 = AbstractC6552oM.c0(arrayList2, list);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : lj3.c) {
            if (!hashSet2.contains(Long.valueOf(((IJ2) obj2).a))) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayListC1 = AbstractC6552oM.c0(arrayList3, list2);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : lj3.d) {
            if (!hashSet3.contains(Long.valueOf(((KJ2) obj3).a))) {
                arrayList4.add(obj3);
            }
        }
        return LJ2.a(lj2, bl1, arrayListC0, arrayListC1, AbstractC6552oM.k0(AbstractC6552oM.c0(arrayList4, list3), new O92(18)), null, 48);
    }

    public static final void e(Image.Plane plane, int i, int i2, byte[] bArr, int i3, int i4) {
        ByteBuffer buffer = plane.getBuffer();
        buffer.rewind();
        int rowStride = ((plane.getRowStride() + buffer.limit()) - 1) / plane.getRowStride();
        if (rowStride == 0) {
            return;
        }
        int i5 = i / (i2 / rowStride);
        int rowStride2 = 0;
        for (int i6 = 0; i6 < rowStride; i6++) {
            int pixelStride = rowStride2;
            for (int i7 = 0; i7 < i5; i7++) {
                bArr[i3] = buffer.get(pixelStride);
                i3 += i4;
                pixelStride += plane.getPixelStride();
            }
            rowStride2 += plane.getRowStride();
        }
    }
}
