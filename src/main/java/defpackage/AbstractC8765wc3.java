package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.view.MotionEvent;
import androidx.core.content.FileProvider;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: wc3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8765wc3 {
    public static final long a(float f, boolean z) {
        return ((z ? 1L : 0L) & 4294967295L) | (((long) Float.floatToIntBits(f)) << 32);
    }

    public static C5911ly1 b(Context context) throws JSONException {
        String strF;
        List<C3952ee1> listS = C6630oe1.r.f(context).s();
        ArrayList<C5244jU> arrayListF = C2772aE.k.i(context).f();
        List<C5013ic0> listA = C6887pc0.e.F(context).a();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("format", "maya-backup");
        jSONObject.put("version", 1);
        jSONObject.put("createdAt", System.currentTimeMillis());
        jSONObject.put("device", "android");
        jSONObject.put("appVersion", "5.2.73");
        JSONArray jSONArray = new JSONArray();
        for (C3952ee1 c3952ee1 : listS) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", c3952ee1.a);
            jSONObject2.put("text", c3952ee1.b);
            jSONObject2.put("category", c3952ee1.c);
            jSONObject2.put("createdAt", c3952ee1.d);
            if (c3952ee1.e.length() > 0) {
                jSONObject2.put("source", c3952ee1.e);
            }
            jSONObject2.put("type", c3952ee1.f);
            jSONObject2.put("importance", c3952ee1.g);
            jSONObject2.put("origin", c3952ee1.h);
            jSONObject2.put("updatedAt", c3952ee1.i);
            jSONObject2.put("lastUsedAt", c3952ee1.j);
            jSONObject2.put("useCount", c3952ee1.k);
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("memories", jSONArray);
        C2203Ve1 c2203Ve1E = C2203Ve1.o.e(context);
        synchronized (c2203Ve1E.e) {
            LJ2 lj2H = c2203Ve1E.h();
            strF = lj2H.b() ? null : AbstractC8070u13.f(LJ2.a(lj2H, null, null, null, null, null, 47), System.currentTimeMillis());
        }
        if (strF != null) {
            jSONObject.put("memoryV3", new JSONObject(strF));
        }
        JSONArray jSONArray2 = new JSONArray();
        for (C5244jU c5244jU : arrayListF) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("id", c5244jU.a);
            jSONObject3.put("title", c5244jU.b);
            JSONArray jSONArray3 = new JSONArray();
            for (C3040bE c3040bE : c5244jU.c) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("m", c3040bE.a);
                jSONObject4.put("t", c3040bE.b);
                jSONObject4.put("at", c3040bE.c);
                jSONArray3.put(jSONObject4);
            }
            jSONObject3.put("lines", jSONArray3);
            jSONArray2.put(jSONObject3);
        }
        jSONObject.put("conversations", jSONArray2);
        JSONArray jSONArray4 = new JSONArray();
        for (C5013ic0 c5013ic0 : listA) {
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("name", c5013ic0.b);
            jSONObject5.put("number", c5013ic0.c);
            jSONObject5.put("priority", c5013ic0.d);
            jSONObject5.put("isSos", c5013ic0.e);
            jSONObject5.put("sms", c5013ic0.f);
            jSONObject5.put("whatsapp", c5013ic0.g);
            jSONObject5.put("call", c5013ic0.h);
            jSONArray4.put(jSONObject5);
        }
        jSONObject.put("favorites", jSONArray4);
        return new C5911ly1(jSONObject.toString(2), new C9620zo(listS.size(), arrayListF.size(), listA.size(), System.currentTimeMillis(), "5.2.73"));
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0274  */
    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    /* JADX WARN: Code duplicated, block: B:182:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d7  */
    public static AbstractC9352yo c(Context context, Uri uri) {
        Long lValueOf;
        int i;
        int i2;
        C5244jU c5244jU;
        JSONArray jSONArrayOptJSONArray;
        C3040bE c3040bE;
        Object nu1;
        int size;
        ArrayList arrayList;
        try {
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(uri, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                try {
                    long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                    AbstractC8254uh3.a(assetFileDescriptorOpenAssetFileDescriptor, null);
                    lValueOf = Long.valueOf(length);
                    if (length < 0) {
                        lValueOf = null;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC8254uh3.a(assetFileDescriptorOpenAssetFileDescriptor, th);
                        throw th2;
                    }
                }
            } else {
                lValueOf = null;
            }
        } catch (Exception unused) {
        }
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            if (jLongValue > 33554432) {
                return f(jLongValue);
            }
        }
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                return new C8816wo("File padhi nahi ja saki.");
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(65536);
                byte[] bArr = new byte[65536];
                while (true) {
                    int i3 = inputStreamOpenInputStream.read(bArr);
                    if (i3 < 0) {
                        String str = new String(byteArrayOutputStream.toByteArray(), SD.a);
                        AbstractC8254uh3.a(inputStreamOpenInputStream, null);
                        try {
                            JSONObject jSONObject = new JSONObject(str);
                            if (!AbstractC2894ag3.b(jSONObject.optString("format"), "maya-backup")) {
                                return new C8816wo("Ye Maya ki backup file nahi hai — sahi file chuno.");
                            }
                            int i4 = 1;
                            if (jSONObject.optInt("version", 1) > 1) {
                                return new C8816wo("Ye backup Maya ke naye version ka hai — pehle app update karo, fir restore karo.");
                            }
                            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("memories");
                            if (jSONArrayOptJSONArray2 == null) {
                                jSONArrayOptJSONArray2 = new JSONArray();
                            }
                            ArrayList arrayList2 = new ArrayList();
                            int length2 = jSONArrayOptJSONArray2.length();
                            int i5 = 0;
                            while (i5 < length2) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i5);
                                if (jSONObjectOptJSONObject == null) {
                                    arrayList = arrayList2;
                                } else {
                                    String strJ = AbstractC0094Ax.j("text", jSONObjectOptJSONObject);
                                    if (strJ.length() == 0) {
                                        arrayList = arrayList2;
                                    } else {
                                        long jOptLong = jSONObjectOptJSONObject.optLong("id");
                                        long jOptLong2 = jSONObjectOptJSONObject.optLong("createdAt", System.currentTimeMillis());
                                        String strOptString = jSONObjectOptJSONObject.optString("category", "general");
                                        if (strOptString.length() == 0) {
                                            strOptString = "general";
                                        }
                                        int i6 = AbstractC9316yf3.i(jSONObjectOptJSONObject.optInt("importance", 2), i4, 3);
                                        String strOptString2 = jSONObjectOptJSONObject.optString("type", "");
                                        if (strOptString2.length() == 0) {
                                            strOptString2 = AbstractC9041xe1.a(strOptString, strJ);
                                        }
                                        String str2 = strOptString2;
                                        String strOptString3 = jSONObjectOptJSONObject.optString("origin", "");
                                        if (strOptString3.length() == 0) {
                                            strOptString3 = "explicit";
                                        }
                                        String str3 = strOptString3;
                                        if (jOptLong == 0) {
                                            jOptLong = System.currentTimeMillis() + ((long) i5);
                                        }
                                        String str4 = strOptString;
                                        arrayList = arrayList2;
                                        arrayList.add(new C3952ee1(jOptLong, strJ, str4, jOptLong2, jSONObjectOptJSONObject.optString("source", ""), str2, i6, str3, jSONObjectOptJSONObject.optLong("updatedAt", jOptLong2), jSONObjectOptJSONObject.optLong("lastUsedAt", jOptLong2), jSONObjectOptJSONObject.optInt("useCount", 0), null, 0L, null, 260096));
                                    }
                                }
                                i5++;
                                arrayList2 = arrayList;
                                length2 = length2;
                                i4 = 1;
                            }
                            ArrayList arrayList3 = arrayList2;
                            int iC = arrayList3.isEmpty() ^ true ? C6630oe1.r.f(context).c(arrayList3, V50.O) : 0;
                            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("memoryV3");
                            if (jSONObjectOptJSONObject2 != null) {
                                C2203Ve1 c2203Ve1E = C2203Ve1.o.e(context);
                                try {
                                    nu1 = AbstractC8070u13.b(jSONObjectOptJSONObject2.toString());
                                } catch (Throwable th3) {
                                    nu1 = new NU1(th3);
                                }
                                if (nu1 instanceof NU1) {
                                    nu1 = null;
                                }
                                LJ2 lj2 = (LJ2) nu1;
                                if (lj2 == null) {
                                    size = 0;
                                } else {
                                    synchronized (c2203Ve1E.e) {
                                        LJ2 lj2H = c2203Ve1E.h();
                                        LJ2 lj2D = AbstractC3692df3.d(lj2H, lj2);
                                        size = (!AbstractC2894ag3.b(lj2D.a, lj2H.a) ? 1 : 0) + (lj2D.b.size() - lj2H.b.size()) + (lj2D.d.size() - lj2H.d.size());
                                        if (lj2D.equals(lj2H) || !c2203Ve1E.j(LJ2.a(lj2D, null, null, null, null, null, 47))) {
                                            size = 0;
                                        }
                                    }
                                    c2203Ve1E.k();
                                }
                                iC += size;
                            }
                            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("conversations");
                            if (jSONArrayOptJSONArray3 == null) {
                                jSONArrayOptJSONArray3 = new JSONArray();
                            }
                            ArrayList<C5244jU> arrayList4 = new ArrayList();
                            int length3 = jSONArrayOptJSONArray3.length();
                            for (int i7 = 0; i7 < length3; i7++) {
                                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray3.optJSONObject(i7);
                                if (jSONObjectOptJSONObject3 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("lines")) != null) {
                                    ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                                    ArrayList arrayList5 = new ArrayList();
                                    for (YB0 it = zb0O.iterator(); it.Q; it = it) {
                                        JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray.optJSONObject(it.a());
                                        if (jSONObjectOptJSONObject4 == null) {
                                            c3040bE = null;
                                        } else {
                                            String strOptString4 = jSONObjectOptJSONObject4.optString("t");
                                            if (AbstractC8011tn2.o(strOptString4)) {
                                                c3040bE = null;
                                            } else {
                                                c3040bE = new C3040bE(jSONObjectOptJSONObject4.optLong("at"), strOptString4, jSONObjectOptJSONObject4.optBoolean("m"));
                                            }
                                        }
                                        if (c3040bE != null) {
                                            arrayList5.add(c3040bE);
                                        }
                                        jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                                    }
                                    if (!arrayList5.isEmpty()) {
                                        arrayList4.add(new C5244jU(jSONObjectOptJSONObject3.optLong("id"), jSONObjectOptJSONObject3.optString("title"), arrayList5));
                                    }
                                }
                            }
                            if (!arrayList4.isEmpty()) {
                                C2772aE c2772aEI = C2772aE.k.i(context);
                                synchronized (c2772aEI) {
                                    try {
                                        c2772aEI.c();
                                        Iterable iterable = (Iterable) c2772aEI.g.getValue();
                                        int iF = PU0.f(AbstractC7088qM.r(iterable, 10));
                                        if (iF < 16) {
                                            iF = 16;
                                        }
                                        LinkedHashMap linkedHashMap = new LinkedHashMap(iF);
                                        for (Object obj : iterable) {
                                            linkedHashMap.put(Long.valueOf(((C5244jU) obj).a), obj);
                                        }
                                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
                                        i2 = 0;
                                        for (C5244jU c5244jU2 : arrayList4) {
                                            if (c5244jU2.a != 0 && !c5244jU2.c.isEmpty()) {
                                                long j = c5244jU2.a;
                                                if (j != c2772aEI.i && ((c5244jU = (C5244jU) linkedHashMap2.get(Long.valueOf(j))) == null || c5244jU2.c.size() > c5244jU.c.size())) {
                                                    linkedHashMap2.put(Long.valueOf(c5244jU2.a), c5244jU2);
                                                    i2++;
                                                }
                                            }
                                        }
                                        if (i2 > 0) {
                                            C2544Yl2 c2544Yl2 = c2772aEI.g;
                                            List listL0 = AbstractC6552oM.l0(AbstractC6552oM.k0(linkedHashMap2.values(), new C8751wa(19)), 50);
                                            c2544Yl2.getClass();
                                            c2544Yl2.j(null, listL0);
                                            c2772aEI.e();
                                        }
                                    } catch (Throwable th4) {
                                        throw th4;
                                    }
                                }
                                i = i2;
                            } else {
                                i = 0;
                            }
                            JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("favorites");
                            if (jSONArrayOptJSONArray4 == null) {
                                jSONArrayOptJSONArray4 = new JSONArray();
                            }
                            C6887pc0 c6887pc0F = C6887pc0.e.F(context);
                            int length4 = jSONArrayOptJSONArray4.length();
                            int i8 = 0;
                            for (int i9 = 0; i9 < length4; i9++) {
                                JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray4.optJSONObject(i9);
                                if (jSONObjectOptJSONObject5 != null) {
                                    String strJ2 = AbstractC0094Ax.j("name", jSONObjectOptJSONObject5);
                                    String strJ3 = AbstractC0094Ax.j("number", jSONObjectOptJSONObject5);
                                    if (strJ2.length() != 0 && strJ3.length() != 0) {
                                        c6887pc0F.h(strJ2, strJ3, jSONObjectOptJSONObject5.optInt("priority", 5), jSONObjectOptJSONObject5.optBoolean("isSos", true), jSONObjectOptJSONObject5.optBoolean("sms", true), jSONObjectOptJSONObject5.optBoolean("whatsapp", true), jSONObjectOptJSONObject5.optBoolean("call", true));
                                        i8++;
                                    }
                                }
                            }
                            return new C9084xo(new C9620zo(iC, i, i8, jSONObject.optLong("createdAt"), jSONObject.optString("appVersion")));
                        } catch (Exception unused2) {
                            return new C8816wo("Ye Maya ki backup file nahi lag rahi (JSON galat hai).");
                        }
                    }
                    if (byteArrayOutputStream.size() + i3 > 33554432) {
                        C8816wo c8816woF = f(byteArrayOutputStream.size() + i3);
                        AbstractC8254uh3.a(inputStreamOpenInputStream, null);
                        return c8816woF;
                    }
                    byteArrayOutputStream.write(bArr, 0, i3);
                }
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    AbstractC8254uh3.a(inputStreamOpenInputStream, th5);
                    throw th6;
                }
            }
        } catch (Exception e) {
            return new C8816wo(AbstractC1329Mu.h("File padhne me dikkat: ", e.getMessage()));
        } catch (OutOfMemoryError unused3) {
            return new C8816wo("File itni badi hai ki khul nahi paayi — sahi backup file chuno.");
        }
    }

    public static C5911ly1 d(Context context) {
        try {
            C5911ly1 c5911ly1B = b(context);
            String str = (String) c5911ly1B.O;
            C9620zo c9620zo = (C9620zo) c5911ly1B.P;
            File file = new File(context.getCacheDir(), "backups");
            file.mkdirs();
            File file2 = new File(file, "maya-backup-" + new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date()) + ".json");
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file3 : fileArrListFiles) {
                    if (!AbstractC2894ag3.b(file3, file2)) {
                        file3.delete();
                    }
                }
            }
            AbstractC3946ed0.q(file2, str);
            Uri uriD = FileProvider.d(context, context.getPackageName() + ".fileprovider", file2);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("application/json");
            intent.putExtra("android.intent.extra.STREAM", uriD);
            intent.putExtra("android.intent.extra.SUBJECT", file2.getName());
            intent.addFlags(1);
            Intent intentCreateChooser = Intent.createChooser(intent, "Maya backup bhejo");
            intentCreateChooser.addFlags(268435456);
            return new C5911ly1(intentCreateChooser, c9620zo);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void e(C7613sJ1 c7613sJ1, long j, InterfaceC0139Bi0 interfaceC0139Bi0, boolean z) {
        C7416rb c7416rb = c7613sJ1.b;
        MotionEvent motionEvent = c7416rb != null ? (MotionEvent) ((YJ1) c7416rb.R).Q : null;
        if (motionEvent == null) {
            throw new IllegalArgumentException("The PointerEvent receiver cannot have a null MotionEvent.".toString());
        }
        int action = motionEvent.getAction();
        if (z) {
            motionEvent.setAction(3);
        }
        motionEvent.offsetLocation(-C1935Sp1.e(j), -C1935Sp1.f(j));
        interfaceC0139Bi0.k(motionEvent);
        motionEvent.offsetLocation(C1935Sp1.e(j), C1935Sp1.f(j));
        motionEvent.setAction(action);
    }

    public static C8816wo f(long j) {
        return new C8816wo(AbstractC2951au1.f(j / ((long) 1048576), "Ye file ", " MB ki hai — Maya ka backup itna bada nahi hota. Lagta hai galat file chun li; .json wali backup file chuno."));
    }

    public static final String g(Context context, int i, int i2, Object... objArr) {
        Object obj = BG2.a;
        Resources resources = BG2.f(context).getResources();
        return objArr.length == 0 ? resources.getQuantityString(i, i2) : resources.getQuantityString(i, i2, Arrays.copyOf(objArr, objArr.length));
    }

    public static final String h(Context context, int i, Object... objArr) {
        Object obj = BG2.a;
        Context contextF = BG2.f(context);
        return objArr.length == 0 ? contextF.getString(i) : contextF.getString(i, Arrays.copyOf(objArr, objArr.length));
    }

    public static AbstractC9352yo i(Context context, Uri uri) {
        try {
            C5911ly1 c5911ly1B = b(context);
            String str = (String) c5911ly1B.O;
            C9620zo c9620zo = (C9620zo) c5911ly1B.P;
            OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri, "wt");
            if (outputStreamOpenOutputStream == null) {
                return new C8816wo("File likhne ke liye khul nahi paayi.");
            }
            try {
                outputStreamOpenOutputStream.write(str.getBytes(SD.a));
                outputStreamOpenOutputStream.flush();
                AbstractC8254uh3.a(outputStreamOpenOutputStream, null);
                return new C9084xo(c9620zo);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(outputStreamOpenOutputStream, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            return new C8816wo(AbstractC1329Mu.h("Backup save nahi ho paaya: ", e.getMessage()));
        }
    }
}
