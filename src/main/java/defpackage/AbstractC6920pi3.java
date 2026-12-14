package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: pi3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6920pi3 {
    public static C6986pz0 a;

    /* JADX WARN: Code duplicated, block: B:101:0x0181  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fa  */
    public static C2829aS0 a(String str) {
        Object nu1;
        FT0 ft0;
        try {
            nu1 = new JSONObject(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        C6313nT0 c6313nT0 = null;
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (jSONObject == null || !jSONObject.has("stats")) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("stats");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        int iOptInt = jSONObjectOptJSONObject.optInt("played", 0);
        if (iOptInt < 0) {
            iOptInt = 0;
        }
        int iOptInt2 = jSONObjectOptJSONObject.optInt("won", 0);
        if (iOptInt2 < 0) {
            iOptInt2 = 0;
        }
        GT0 gt0 = new GT0(iOptInt, iOptInt2);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("current");
        if (jSONObjectOptJSONObject2 != null) {
            int iOptInt3 = jSONObjectOptJSONObject2.optInt("players", 0);
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("tokens");
            if (jSONArrayOptJSONArray != null) {
                ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
                YB0 it = zb0O.iterator();
                while (it.Q) {
                    JSONArray jSONArrayOptJSONArray2 = jSONArrayOptJSONArray.optJSONArray(it.a());
                    if (jSONArrayOptJSONArray2 != null) {
                        int length = jSONArrayOptJSONArray2.length();
                        int[] iArr = new int[length];
                        for (int i = 0; i < length; i++) {
                            iArr[i] = jSONArrayOptJSONArray2.optInt(i, -99);
                        }
                        arrayList.add(iArr);
                    }
                }
                Set set = FT0.g;
                int iOptInt4 = jSONObjectOptJSONObject2.optInt("turn", 0);
                int iOptInt5 = jSONObjectOptJSONObject2.optInt("sixes", 0);
                int iOptInt6 = jSONObjectOptJSONObject2.optInt("winner", -1);
                V50 v50 = V50.O;
                if (2 > iOptInt3 || iOptInt3 >= 5 || arrayList.size() != iOptInt3 || iOptInt4 < 0 || iOptInt4 >= iOptInt3 || iOptInt5 < 0 || iOptInt5 >= 3) {
                    ft0 = null;
                } else if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            int[] iArr2 = (int[]) it2.next();
                            if (iArr2.length == 4) {
                                int length2 = iArr2.length;
                                int i2 = 0;
                                while (true) {
                                    if (i2 < length2) {
                                        int i3 = iArr2[i2];
                                        if (i3 >= -1 && i3 <= 56) {
                                            i2++;
                                        }
                                    }
                                }
                            }
                        } else if (-1 <= iOptInt6) {
                        }
                        ft0 = null;
                    }
                } else if (-1 <= iOptInt6 || iOptInt6 >= iOptInt3) {
                    ft0 = null;
                } else {
                    int[][] iArr3 = new int[iOptInt3][];
                    for (int i4 = 0; i4 < iOptInt3; i4++) {
                        int[] iArr4 = (int[]) arrayList.get(i4);
                        iArr3[i4] = Arrays.copyOf(iArr4, iArr4.length);
                    }
                    ft0 = new FT0(iOptInt3, iArr3, iOptInt4, iOptInt5, iOptInt6, v50);
                }
                if (ft0 == null) {
                    c6313nT0 = null;
                } else {
                    int iOptInt7 = jSONObjectOptJSONObject2.optInt("human", 0);
                    Integer numValueOf = Integer.valueOf(iOptInt7);
                    if (iOptInt7 < 0 || iOptInt7 >= iOptInt3) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        int iIntValue = numValueOf.intValue();
                        int iOptInt8 = jSONObjectOptJSONObject2.optInt("roll", 0);
                        Integer numValueOf2 = Integer.valueOf(iOptInt8);
                        if (iOptInt8 < 0 || iOptInt8 >= 7) {
                            numValueOf2 = null;
                        }
                        int iIntValue2 = (ft0.c != iIntValue || ft0.e()) ? 0 : numValueOf2 != null ? numValueOf2.intValue() : 0;
                        long jOptLong = jSONObjectOptJSONObject2.optLong("seed", 0L);
                        int iOptInt9 = jSONObjectOptJSONObject2.optInt("passes", 0);
                        c6313nT0 = new C6313nT0(ft0, iIntValue, iIntValue2, jOptLong, iOptInt9 < 0 ? 0 : iOptInt9, jSONObjectOptJSONObject2.optLong("startedAt", 0L));
                    } else {
                        c6313nT0 = null;
                    }
                }
            }
        } else {
            c6313nT0 = null;
        }
        return new C2829aS0(gt0, c6313nT0);
    }

    public static String b(C2829aS0 c2829aS0) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("v", 1);
        JSONObject jSONObject2 = new JSONObject();
        GT0 gt0 = c2829aS0.a;
        jSONObject.put("stats", jSONObject2.put("played", gt0.a).put("won", gt0.b));
        C6313nT0 c6313nT0 = c2829aS0.b;
        if (c6313nT0 != null) {
            JSONObject jSONObject3 = new JSONObject();
            FT0 ft0 = c6313nT0.a;
            jSONObject3.put("players", ft0.a);
            jSONObject3.put("human", c6313nT0.b);
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < ft0.a; i++) {
                int[] iArr = ft0.b[i];
                jSONArray.put(new JSONArray((Collection) AbstractC0450Ei.P(Arrays.copyOf(iArr, iArr.length))));
            }
            jSONObject3.put("tokens", jSONArray);
            jSONObject3.put("turn", ft0.c);
            jSONObject3.put("sixes", ft0.d);
            jSONObject3.put("winner", ft0.e);
            jSONObject3.put("roll", c6313nT0.c);
            jSONObject3.put("seed", c6313nT0.d);
            jSONObject3.put("passes", c6313nT0.e);
            jSONObject3.put("startedAt", c6313nT0.f);
            jSONObject.put("current", jSONObject3);
        }
        return jSONObject.toString();
    }

    /* JADX WARN: Code duplicated, block: B:139:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:140:0x01e6  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    public static JSONObject c(Context context, List list) throws JSONException {
        Uri uri;
        Object nu1;
        Object nu2;
        int i;
        String strConcat;
        boolean z;
        Throwable th;
        File file = new File(context.getCacheDir(), "shared_audio");
        file.mkdirs();
        long jCurrentTimeMillis = System.currentTimeMillis() - 3600000;
        int i2 = 0;
        try {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile() && file2.lastModified() < jCurrentTimeMillis) {
                        file2.delete();
                    }
                }
            }
        } catch (Throwable unused) {
        }
        JSONArray jSONArray = new JSONArray();
        List listL0 = AbstractC6552oM.l0(list, 5);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        int i3 = 0;
        for (Object obj : listL0) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            Uri uri2 = (Uri) obj;
            try {
                uri = uri2;
                try {
                    Cursor cursorQuery = context.getContentResolver().query(uri2, null, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            int columnIndex = cursorQuery.getColumnIndex("_display_name");
                            nu1 = (columnIndex < 0 || !cursorQuery.moveToFirst()) ? null : cursorQuery.getString(columnIndex);
                            AbstractC8254uh3.a(cursorQuery, null);
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                AbstractC8254uh3.a(cursorQuery, th2);
                                throw th3;
                            }
                        }
                    } else {
                        nu1 = null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    nu1 = new NU1(th);
                }
            } catch (Throwable th5) {
                th = th5;
                uri = uri2;
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            String str = (String) nu1;
            if (str == null || !(!AbstractC8011tn2.o(str))) {
                str = null;
            }
            if (str == null) {
                str = "voice note";
            }
            String str2 = str;
            try {
                nu2 = context.getContentResolver().getType(uri);
            } catch (Throwable th6) {
                nu2 = new NU1(th6);
            }
            if (nu2 instanceof NU1) {
                nu2 = null;
            }
            String str3 = (String) nu2;
            String strSubstring = "";
            if (str3 == null) {
                str3 = "";
            }
            JSONObject jSONObjectA = AbstractC0094Ax.A("name", str2, "mime", str3);
            int iP = AbstractC5868ln2.P(str2, '.', i2, 6);
            if (1 <= iP && iP < str2.length() - 1) {
                strSubstring = str2.substring(iP + 1);
            }
            StringBuilder sb = new StringBuilder();
            int length = strSubstring.length();
            for (int i5 = 0; i5 < length; i5++) {
                char cCharAt = strSubstring.charAt(i5);
                if (Character.isLetterOrDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String lowerCase = AbstractC5868ln2.p0(5, sb.toString()).toLowerCase(Locale.ROOT);
            if (AbstractC8011tn2.o(lowerCase)) {
                lowerCase = "bin";
            }
            File file3 = new File(file, jCurrentTimeMillis2 + "_" + i3 + "." + lowerCase);
            try {
                InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream == null) {
                    strConcat = "Ye file khul hi nahi paayi — dobara share karke dekho.";
                    AbstractC8254uh3.a(inputStreamOpenInputStream, null);
                    i = 0;
                } else {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file3);
                        try {
                            byte[] bArr = new byte[65536];
                            long j = 0;
                            while (true) {
                                int i6 = inputStreamOpenInputStream.read(bArr);
                                if (i6 <= 0) {
                                    i = 0;
                                    z = false;
                                    th = null;
                                    break;
                                }
                                j += (long) i6;
                                if (j > 15728640) {
                                    th = null;
                                    i = 0;
                                    z = true;
                                    break;
                                }
                                i = 0;
                                try {
                                    fileOutputStream.write(bArr, 0, i6);
                                } catch (Throwable th7) {
                                    th = th7;
                                    Throwable th8 = th;
                                    try {
                                        throw th8;
                                    } catch (Throwable th9) {
                                        AbstractC8254uh3.a(fileOutputStream, th8);
                                        throw th9;
                                    }
                                }
                            }
                            try {
                                AbstractC8254uh3.a(fileOutputStream, th);
                                try {
                                    AbstractC8254uh3.a(inputStreamOpenInputStream, th);
                                    if (z) {
                                        file3.delete();
                                        strConcat = "Ye file bahut badi hai (15 MB se zyada) — itna lamba audio main ek baar me nahi sun paati.";
                                    } else if (j == 0) {
                                        file3.delete();
                                        strConcat = "Ye file khaali aayi — kuch bheja hi nahi gaya.";
                                    } else {
                                        strConcat = null;
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    try {
                                        file3.delete();
                                    } catch (Throwable unused2) {
                                    }
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = "unknown";
                                    }
                                    strConcat = "File padhne me dikkat aa gayi: ".concat(message);
                                    if (strConcat == null) {
                                        jSONObjectA.put("path", file3.getAbsolutePath());
                                    } else {
                                        jSONObjectA.put("error", strConcat);
                                    }
                                    jSONArray.put(jSONObjectA);
                                    i3 = i4;
                                    i2 = i;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                Throwable th11 = th;
                                try {
                                    throw th11;
                                } catch (Throwable th12) {
                                    AbstractC8254uh3.a(inputStreamOpenInputStream, th11);
                                    throw th12;
                                }
                            }
                        } catch (Throwable th13) {
                            th = th13;
                            i = 0;
                        }
                    } catch (Throwable th14) {
                        th = th14;
                        i = 0;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                i = 0;
            }
            if (strConcat == null) {
                jSONObjectA.put("path", file3.getAbsolutePath());
            } else {
                jSONObjectA.put("error", strConcat);
            }
            jSONArray.put(jSONObjectA);
            i3 = i4;
            i2 = i;
        }
        int i7 = i2;
        JSONObject jSONObjectPut = new JSONObject().put("items", jSONArray);
        int size = list.size() - listL0.size();
        return jSONObjectPut.put("dropped", size < 0 ? i7 : size);
    }
}
