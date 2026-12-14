package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Range;
import androidx.security.crypto.MasterKey;
import androidx.work.impl.WorkDatabase;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.File;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: pr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6956pr2 implements KM1, InterfaceC4673hK2 {
    public static final C7324rE0 T = new C7324rE0();
    public static volatile C6956pr2 U;
    public final /* synthetic */ int O;
    public Object P;
    public Object Q;
    public Object R;
    public Object S;

    public /* synthetic */ C6956pr2(int i) {
        this.O = i;
    }

    @Override // defpackage.InterfaceC4137fK2
    public long b(AbstractC0430Ed abstractC0430Ed, AbstractC0430Ed abstractC0430Ed2, AbstractC0430Ed abstractC0430Ed3) {
        Iterator it = AbstractC9316yf3.o(0, abstractC0430Ed.b()).iterator();
        long jMax = 0;
        while (((YB0) it).Q) {
            int iA = ((TB0) it).a();
            jMax = Math.max(jMax, ((InterfaceC0534Fd) this.P).get(iA).b(abstractC0430Ed.a(iA), abstractC0430Ed2.a(iA), abstractC0430Ed3.a(iA)));
        }
        return jMax;
    }

    public C7197ql c() {
        String strJ = ((Integer) this.P) == null ? " audioSource" : "";
        if (((Integer) this.Q) == null) {
            strJ = strJ.concat(" sampleRate");
        }
        if (((Integer) this.R) == null) {
            strJ = AbstractC3708dj.j(strJ, " channelCount");
        }
        if (((Integer) this.S) == null) {
            strJ = AbstractC3708dj.j(strJ, " audioFormat");
        }
        if (!strJ.isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(strJ));
        }
        int iIntValue = ((Integer) this.P).intValue();
        int iIntValue2 = ((Integer) this.Q).intValue();
        int iIntValue3 = ((Integer) this.R).intValue();
        int iIntValue4 = ((Integer) this.S).intValue();
        C7197ql c7197ql = new C7197ql(iIntValue, iIntValue2, iIntValue3, iIntValue4);
        String strJ2 = iIntValue == -1 ? " audioSource" : "";
        if (iIntValue2 <= 0) {
            strJ2 = strJ2.concat(" sampleRate");
        }
        if (iIntValue3 <= 0) {
            strJ2 = AbstractC3708dj.j(strJ2, " channelCount");
        }
        if (iIntValue4 == -1) {
            strJ2 = AbstractC3708dj.j(strJ2, " audioFormat");
        }
        if (strJ2.isEmpty()) {
            return c7197ql;
        }
        throw new IllegalArgumentException("Required settings missing or non-positive:".concat(strJ2));
    }

    public C1194Lm d() {
        String strJ = ((AW2) this.P) == null ? " qualitySelector" : "";
        if (((Range) this.Q) == null) {
            strJ = strJ.concat(" frameRate");
        }
        if (((Range) this.R) == null) {
            strJ = AbstractC3708dj.j(strJ, " bitrate");
        }
        if (((Integer) this.S) == null) {
            strJ = AbstractC3708dj.j(strJ, " aspectRatio");
        }
        if (strJ.isEmpty()) {
            return new C1194Lm((AW2) this.P, (Range) this.Q, (Range) this.R, ((Integer) this.S).intValue());
        }
        throw new IllegalStateException("Missing required properties:".concat(strJ));
    }

    public C6420nr2 e(C3382cW2 c3382cW2) {
        DW1 dw1G = DW1.g(2, "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
        String str = c3382cW2.a;
        if (str == null) {
            dw1G.A(1);
        } else {
            dw1G.q(1, str);
        }
        dw1G.b0(2, c3382cW2.b);
        WorkDatabase workDatabase = (WorkDatabase) this.P;
        workDatabase.b();
        C6420nr2 c6420nr2 = null;
        String string = null;
        Cursor cursorN = workDatabase.n(dw1G, null);
        try {
            int iE = AbstractC9137y03.e(cursorN, "work_spec_id");
            int iE2 = AbstractC9137y03.e(cursorN, "generation");
            int iE3 = AbstractC9137y03.e(cursorN, "system_id");
            if (cursorN.moveToFirst()) {
                if (!cursorN.isNull(iE)) {
                    string = cursorN.getString(iE);
                }
                c6420nr2 = new C6420nr2(string, cursorN.getInt(iE2), cursorN.getInt(iE3));
            }
            return c6420nr2;
        } finally {
            cursorN.close();
            dw1G.m();
        }
    }

    public long[] f(String str, List list) {
        GF2 gf2 = (GF2) this.P;
        int[] iArrA = gf2.a(str);
        if (iArrA.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
        arrayList.add(0);
        Z2 z2 = (Z2) this.Q;
        for (C9474zF2 c9474zF2 : AbstractC6552oM.m0(z2.a, list)) {
            int[] iArrA2 = gf2.a(c9474zF2.b);
            if (iArrA2.length != 0) {
                for (int i : (int[]) (c9474zF2.a ? this.R : this.S)) {
                    arrayList.add(Integer.valueOf(i));
                }
                int length = iArrA2.length;
                for (int iMax = Math.max(0, iArrA2.length - z2.b); iMax < length; iMax++) {
                    arrayList.add(Integer.valueOf(iArrA2[iMax]));
                }
                arrayList.add(2);
            }
        }
        arrayList.add(2);
        int iMin = Math.min(iArrA.length, z2.c);
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(Integer.valueOf(iArrA[i2]));
        }
        arrayList.add(2);
        int size = arrayList.size();
        long[] jArr = new long[size];
        for (int i3 = 0; i3 < size; i3++) {
            jArr[i3] = ((Number) arrayList.get(i3)).intValue();
        }
        return jArr;
    }

    public void g(C6420nr2 c6420nr2) {
        WorkDatabase workDatabase = (WorkDatabase) this.P;
        workDatabase.b();
        workDatabase.c();
        try {
            ((MY) this.Q).g(c6420nr2);
            workDatabase.p();
        } finally {
            workDatabase.k();
        }
    }

    @Override // defpackage.KM1
    public Object get() {
        Context context = (Context) ((KM1) this.P).get();
        Q70 q70 = (Q70) ((KM1) this.Q).get();
        C6933pm c6933pm = (C6933pm) ((KM1) this.R).get();
        return new YD0(context, q70, c6933pm);
    }

    public JSONObject h() {
        synchronized (this.S) {
            try {
                try {
                    String str = X53.b((File) this.R, C2248Vp2.T).a;
                    if (str == null) {
                        return new JSONObject().put("last_pull_ts", 0.0d).put("known", new JSONObject());
                    }
                    JSONObject jSONObject = new JSONObject(str);
                    if (!jSONObject.has("known")) {
                        jSONObject.put("known", new JSONObject());
                    }
                    if (!jSONObject.has("last_pull_ts")) {
                        jSONObject.put("last_pull_ts", 0.0d);
                    }
                    return jSONObject;
                } catch (Exception e) {
                    e.getMessage();
                }
            } catch (Throwable th) {
                throw th;
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public Object i(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C1524Oq2 c1524Oq2;
        JSONObject jSONObjectH;
        C6956pr2 c6956pr2;
        double d;
        JSONObject jSONObject;
        boolean z;
        if (interfaceC4174fU instanceof C1524Oq2) {
            c1524Oq2 = (C1524Oq2) interfaceC4174fU;
            int i = c1524Oq2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1524Oq2.W = i - Integer.MIN_VALUE;
            } else {
                c1524Oq2 = new C1524Oq2(this, interfaceC4174fU);
            }
        } else {
            c1524Oq2 = new C1524Oq2(this, interfaceC4174fU);
        }
        Object objH = c1524Oq2.U;
        XU xu = XU.O;
        int i2 = c1524Oq2.W;
        String str = "last_pull_ts";
        if (i2 == 0) {
            Gg3.i(objH);
            jSONObjectH = h();
            double dOptDouble = jSONObjectH.optDouble("last_pull_ts", 0.0d);
            c1524Oq2.R = this;
            c1524Oq2.S = jSONObjectH;
            c1524Oq2.T = dOptDouble;
            c1524Oq2.W = 1;
            C8289uq0 c8289uq0 = C5124j2.f;
            C5124j2 c5124j2 = (C5124j2) this.P;
            c5124j2.getClass();
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new R1(c5124j2, "GET", "/sync/facts?since=" + dOptDouble, null, null), c1524Oq2);
            if (objH == xu) {
                return xu;
            }
            c6956pr2 = this;
            d = dOptDouble;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d = c1524Oq2.T;
            jSONObjectH = c1524Oq2.S;
            c6956pr2 = c1524Oq2.R;
            Gg3.i(objH);
        }
        JSONObject jSONObject2 = (JSONObject) objH;
        if (jSONObject2 == null) {
            return new Integer(0);
        }
        JSONObject jSONObject3 = jSONObjectH.getJSONObject("known");
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("facts");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        int length = jSONArrayOptJSONArray.length();
        int i3 = 0;
        while (i3 < length) {
            JSONObject jSONObject4 = jSONArrayOptJSONArray.getJSONObject(i3);
            String strOptString = jSONObject4.optString("fact_id");
            JSONObject jSONObject5 = jSONObject2;
            JSONArray jSONArray = jSONArrayOptJSONArray;
            int i4 = length;
            double dOptDouble2 = jSONObject4.optDouble("updated_at", 0.0d);
            String str2 = str;
            double d2 = d;
            double dOptDouble3 = jSONObject4.optDouble("created_at", 0.0d);
            if (jSONObject4.optBoolean("deleted", false)) {
                Long lK = AbstractC7743sn2.k(strOptString);
                if (lK != null) {
                    jSONObject = jSONObjectH;
                    hashSet.add(new Long(lK.longValue()));
                } else {
                    jSONObject = jSONObjectH;
                }
                jSONObject3.put(strOptString, new JSONObject().put("updated_at", dOptDouble2).put("created_at", dOptDouble3).put("deleted", true));
            } else {
                jSONObject = jSONObjectH;
                Long lK2 = AbstractC7743sn2.k(strOptString);
                if (lK2 != null) {
                    long jLongValue = lK2.longValue();
                    String strOptString2 = jSONObject4.optString("text");
                    String strOptString3 = jSONObject4.optString("category", "general");
                    arrayList.add(new C3952ee1(jLongValue, strOptString2, strOptString3.length() == 0 ? "general" : strOptString3, (long) (((double) 1000) * dOptDouble3), jSONObject4.optString("source", ""), null, 0, null, 0L, 0L, 0, null, 0L, null, 262112));
                    z = false;
                    JSONObject jSONObjectPut = new JSONObject().put("updated_at", dOptDouble2).put("created_at", dOptDouble3).put("deleted", false);
                    String strG = NK.g(((C3952ee1) AbstractC6552oM.R(arrayList)).b, "\u001f", ((C3952ee1) AbstractC6552oM.R(arrayList)).c);
                    int length2 = strG.length();
                    long jCharAt = -3750763034362895579L;
                    for (int i5 = 0; i5 < length2; i5++) {
                        jCharAt = (jCharAt ^ ((long) strG.charAt(i5))) * 1099511628211L;
                    }
                    jSONObject3.put(strOptString, jSONObjectPut.put("fp", Long.toHexString(jCharAt)));
                }
                i3++;
                c6956pr2 = c6956pr2;
                jSONObject2 = jSONObject5;
                str = str2;
                jSONArrayOptJSONArray = jSONArray;
                length = i4;
                d = d2;
                jSONObjectH = jSONObject;
            }
            z = false;
            i3++;
            c6956pr2 = c6956pr2;
            jSONObject2 = jSONObject5;
            str = str2;
            jSONArrayOptJSONArray = jSONArray;
            length = i4;
            d = d2;
            jSONObjectH = jSONObject;
        }
        JSONObject jSONObject6 = jSONObject2;
        int iC = ((C6630oe1) c6956pr2.Q).c(arrayList, hashSet);
        jSONObjectH.put(str, jSONObject6.optDouble("server_ts", d));
        synchronized (c6956pr2.S) {
            Bb3.o((File) c6956pr2.R, jSONObjectH.toString());
        }
        return new Integer(iC);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object k(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C1628Pq2 c1628Pq2;
        String str;
        String str2;
        JSONObject jSONObject;
        C1316Mq2 c1316Mq2;
        C6956pr2 c6956pr2;
        if (interfaceC4174fU instanceof C1628Pq2) {
            c1628Pq2 = (C1628Pq2) interfaceC4174fU;
            int i = c1628Pq2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1628Pq2.W = i - Integer.MIN_VALUE;
            } else {
                c1628Pq2 = new C1628Pq2(this, interfaceC4174fU);
            }
        } else {
            c1628Pq2 = new C1628Pq2(this, interfaceC4174fU);
        }
        Object objH = c1628Pq2.U;
        XU xu = XU.O;
        int i2 = c1628Pq2.W;
        String str3 = "fp";
        String str4 = "known";
        String str5 = "updated_at";
        if (i2 == 0) {
            Gg3.i(objH);
            JSONObject jSONObjectH = h();
            JSONObject jSONObject2 = jSONObjectH.getJSONObject("known");
            double dCurrentTimeMillis = System.currentTimeMillis() / 1000.0d;
            List listS = ((C6630oe1) this.Q).s();
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                itKeys = itKeys;
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(next);
                if (jSONObjectOptJSONObject != null) {
                    JSONObject jSONObject3 = jSONObject2;
                    XU xu2 = xu;
                    JSONObject jSONObject4 = jSONObjectH;
                    map.put(next, new C1213Lq2(jSONObjectOptJSONObject.optDouble("updated_at", 0.0d), jSONObjectOptJSONObject.optDouble("created_at", 0.0d), jSONObjectOptJSONObject.optBoolean("deleted", false), jSONObjectOptJSONObject.has("fp") ? jSONObjectOptJSONObject.optString("fp") : null));
                    jSONObject2 = jSONObject3;
                    xu = xu2;
                    jSONObjectH = jSONObject4;
                }
            }
            XU xu3 = xu;
            JSONObject jSONObject5 = jSONObjectH;
            HashMap map2 = new HashMap(map);
            ArrayList<C1420Nq2> arrayList = new ArrayList();
            HashSet hashSet = new HashSet(listS.size());
            Iterator it = listS.iterator();
            while (it.hasNext()) {
                C3952ee1 c3952ee1 = (C3952ee1) it.next();
                String str6 = str3;
                str4 = str4;
                long j = c3952ee1.a;
                if (j != 0) {
                    String strValueOf = String.valueOf(j);
                    hashSet.add(strValueOf);
                    C1628Pq2 c1628Pq3 = c1628Pq2;
                    double d = c3952ee1.d / 1000.0d;
                    Iterator it2 = it;
                    String str7 = c3952ee1.b + "\u001f" + c3952ee1.c;
                    int length = str7.length();
                    long jCharAt = -3750763034362895579L;
                    int i3 = 0;
                    while (i3 < length) {
                        jCharAt = (jCharAt ^ ((long) str7.charAt(i3))) * 1099511628211L;
                        i3++;
                        length = length;
                        str7 = str7;
                        str5 = str5;
                    }
                    String str8 = str5;
                    String hexString = Long.toHexString(jCharAt);
                    C1213Lq2 c1213Lq2 = (C1213Lq2) map.get(strValueOf);
                    if (c1213Lq2 == null || c1213Lq2.c || !AbstractC2894ag3.b(c1213Lq2.d, hexString)) {
                        map2.put(strValueOf, new C1213Lq2(dCurrentTimeMillis, d, false, hexString));
                        String str9 = c3952ee1.e;
                        if (str9.length() == 0) {
                            str9 = "android";
                        }
                        arrayList.add(new C1420Nq2(strValueOf, c3952ee1.b, c3952ee1.c, d, dCurrentTimeMillis, false, str9));
                    }
                    it = it2;
                    str3 = str6;
                    c1628Pq2 = c1628Pq3;
                    str5 = str8;
                } else {
                    str3 = str6;
                }
            }
            C1628Pq2 c1628Pq4 = c1628Pq2;
            str = str3;
            str2 = str4;
            String str10 = str5;
            for (Map.Entry entry : map.entrySet()) {
                String str11 = (String) entry.getKey();
                C1213Lq2 c1213Lq3 = (C1213Lq2) entry.getValue();
                if (!hashSet.contains(str11) && !c1213Lq3.c) {
                    map2.put(str11, new C1213Lq2(dCurrentTimeMillis, c1213Lq3.b, true, c1213Lq3.d));
                    arrayList.add(new C1420Nq2(str11, "", "", c1213Lq3.b, dCurrentTimeMillis, true, ""));
                }
            }
            C1316Mq2 c1316Mq3 = new C1316Mq2(arrayList, map2);
            if (arrayList.isEmpty()) {
                return new Integer(0);
            }
            JSONArray jSONArray = new JSONArray();
            for (C1420Nq2 c1420Nq2 : arrayList) {
                String str12 = str10;
                JSONObject jSONObjectPut = new JSONObject().put("fact_id", c1420Nq2.a).put("text", c1420Nq2.b).put("created_at", c1420Nq2.d).put(str12, c1420Nq2.e);
                boolean z = c1420Nq2.f;
                JSONObject jSONObjectPut2 = jSONObjectPut.put("deleted", z);
                if (!z) {
                    jSONObjectPut2.put("category", c1420Nq2.c).put("source", c1420Nq2.g);
                }
                jSONArray.put(jSONObjectPut2);
                str10 = str12;
            }
            str5 = str10;
            JSONObject jSONObjectPut3 = new JSONObject().put("facts", jSONArray);
            c1628Pq4.R = this;
            c1628Pq4.S = jSONObject5;
            c1628Pq4.T = c1316Mq3;
            c1628Pq4.W = 1;
            C5124j2 c5124j2 = (C5124j2) this.P;
            c5124j2.getClass();
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new R1(c5124j2, "POST", "/sync/facts", jSONObjectPut3, null), c1628Pq4);
            if (objH == xu3) {
                return xu3;
            }
            jSONObject = jSONObject5;
            c1316Mq2 = c1316Mq3;
            c6956pr2 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1316Mq2 = c1628Pq2.T;
            jSONObject = c1628Pq2.S;
            C6956pr2 c6956pr3 = c1628Pq2.R;
            Gg3.i(objH);
            str = "fp";
            str2 = "known";
            c6956pr2 = c6956pr3;
        }
        JSONObject jSONObject6 = (JSONObject) objH;
        if (jSONObject6 == null) {
            return new Integer(0);
        }
        Map map3 = c1316Mq2.b;
        c6956pr2.getClass();
        JSONObject jSONObject7 = new JSONObject();
        for (Map.Entry entry2 : map3.entrySet()) {
            String str13 = (String) entry2.getKey();
            C1213Lq2 c1213Lq4 = (C1213Lq2) entry2.getValue();
            JSONObject jSONObjectPut4 = new JSONObject().put(str5, c1213Lq4.a).put("created_at", c1213Lq4.b).put("deleted", c1213Lq4.c);
            String str14 = c1213Lq4.d;
            String str15 = str;
            if (str14 != null) {
                jSONObjectPut4.put(str15, str14);
            }
            jSONObject7.put(str13, jSONObjectPut4);
            str = str15;
        }
        jSONObject.put(str2, jSONObject7);
        synchronized (c6956pr2.S) {
            Bb3.o((File) c6956pr2.R, jSONObject.toString());
        }
        return new Integer(jSONObject6.optInt("applied", 0));
    }

    public void l(AW2 aw2) {
        if (aw2 == null) {
            throw new NullPointerException("Null qualitySelector");
        }
        this.P = aw2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Serializable m(InterfaceC4174fU interfaceC4174fU) {
        C1732Qq2 c1732Qq2;
        C6956pr2 c6956pr2;
        int i;
        if (interfaceC4174fU instanceof C1732Qq2) {
            c1732Qq2 = (C1732Qq2) interfaceC4174fU;
            int i2 = c1732Qq2.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1732Qq2.V = i2 - Integer.MIN_VALUE;
            } else {
                c1732Qq2 = new C1732Qq2(this, interfaceC4174fU);
            }
        } else {
            c1732Qq2 = new C1732Qq2(this, interfaceC4174fU);
        }
        Object objK = c1732Qq2.T;
        XU xu = XU.O;
        int i3 = c1732Qq2.V;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    c6956pr2 = c1732Qq2.R;
                    Gg3.i(objK);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = c1732Qq2.S;
                    Gg3.i(objK);
                }
                return new C5911ly1(new Integer(i), new Integer(((Number) objK).intValue()));
            }
            Gg3.i(objK);
            if (!((C5124j2) this.P).i()) {
                return new C5911ly1(new Integer(0), new Integer(0));
            }
            c1732Qq2.R = this;
            c1732Qq2.V = 1;
            objK = k(c1732Qq2);
            if (objK == xu) {
                return xu;
            }
            c6956pr2 = this;
            int iIntValue = ((Number) objK).intValue();
            c1732Qq2.R = null;
            c1732Qq2.S = iIntValue;
            c1732Qq2.V = 2;
            Object objI = c6956pr2.i(c1732Qq2);
            if (objI == xu) {
                return xu;
            }
            i = iIntValue;
            objK = objI;
            return new C5911ly1(new Integer(i), new Integer(((Number) objK).intValue()));
        } catch (Exception e) {
            e.getMessage();
            return new C5911ly1(new Integer(0), new Integer(0));
        }
    }

    @Override // defpackage.InterfaceC4137fK2
    public AbstractC0430Ed r(long j, AbstractC0430Ed abstractC0430Ed, AbstractC0430Ed abstractC0430Ed2, AbstractC0430Ed abstractC0430Ed3) {
        if (((AbstractC0430Ed) this.R) == null) {
            this.R = abstractC0430Ed3.c();
        }
        AbstractC0430Ed abstractC0430Ed4 = (AbstractC0430Ed) this.R;
        if (abstractC0430Ed4 == null) {
            abstractC0430Ed4 = null;
        }
        int iB = abstractC0430Ed4.b();
        for (int i = 0; i < iB; i++) {
            AbstractC0430Ed abstractC0430Ed5 = (AbstractC0430Ed) this.R;
            if (abstractC0430Ed5 == null) {
                abstractC0430Ed5 = null;
            }
            abstractC0430Ed5.e(((InterfaceC0534Fd) this.P).get(i).d(abstractC0430Ed.a(i), abstractC0430Ed2.a(i), abstractC0430Ed3.a(i), j), i);
        }
        AbstractC0430Ed abstractC0430Ed6 = (AbstractC0430Ed) this.R;
        if (abstractC0430Ed6 == null) {
            return null;
        }
        return abstractC0430Ed6;
    }

    @Override // defpackage.InterfaceC4137fK2
    public AbstractC0430Ed t(long j, AbstractC0430Ed abstractC0430Ed, AbstractC0430Ed abstractC0430Ed2, AbstractC0430Ed abstractC0430Ed3) {
        if (((AbstractC0430Ed) this.Q) == null) {
            this.Q = abstractC0430Ed.c();
        }
        AbstractC0430Ed abstractC0430Ed4 = (AbstractC0430Ed) this.Q;
        if (abstractC0430Ed4 == null) {
            abstractC0430Ed4 = null;
        }
        int iB = abstractC0430Ed4.b();
        for (int i = 0; i < iB; i++) {
            AbstractC0430Ed abstractC0430Ed5 = (AbstractC0430Ed) this.Q;
            if (abstractC0430Ed5 == null) {
                abstractC0430Ed5 = null;
            }
            abstractC0430Ed5.e(((InterfaceC0534Fd) this.P).get(i).c(abstractC0430Ed.a(i), abstractC0430Ed2.a(i), abstractC0430Ed3.a(i), j), i);
        }
        AbstractC0430Ed abstractC0430Ed6 = (AbstractC0430Ed) this.Q;
        if (abstractC0430Ed6 == null) {
            return null;
        }
        return abstractC0430Ed6;
    }

    public String toString() {
        switch (this.O) {
            case 6:
                return "OutputFileOptions{mFile=null, mContentResolver=" + ((ContentResolver) this.P) + ", mSaveCollection=" + ((Uri) this.Q) + ", mContentValues=" + ((ContentValues) this.R) + ", mOutputStream=null, mMetadata=" + ((Ki3) this.S) + "}";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.InterfaceC4137fK2
    public AbstractC0430Ed u(AbstractC0430Ed abstractC0430Ed, AbstractC0430Ed abstractC0430Ed2, AbstractC0430Ed abstractC0430Ed3) {
        if (((AbstractC0430Ed) this.S) == null) {
            this.S = abstractC0430Ed3.c();
        }
        AbstractC0430Ed abstractC0430Ed4 = (AbstractC0430Ed) this.S;
        if (abstractC0430Ed4 == null) {
            abstractC0430Ed4 = null;
        }
        int iB = abstractC0430Ed4.b();
        for (int i = 0; i < iB; i++) {
            AbstractC0430Ed abstractC0430Ed5 = (AbstractC0430Ed) this.S;
            if (abstractC0430Ed5 == null) {
                abstractC0430Ed5 = null;
            }
            abstractC0430Ed5.e(((InterfaceC0534Fd) this.P).get(i).e(abstractC0430Ed.a(i), abstractC0430Ed2.a(i), abstractC0430Ed3.a(i)), i);
        }
        AbstractC0430Ed abstractC0430Ed6 = (AbstractC0430Ed) this.S;
        if (abstractC0430Ed6 == null) {
            return null;
        }
        return abstractC0430Ed6;
    }

    public /* synthetic */ C6956pr2(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
        this.S = obj4;
    }

    public C6956pr2(Context context) {
        this.O = 1;
        this.P = C5124j2.f.l(context);
        this.Q = C6630oe1.r.f(context);
        this.R = new File(context.getFilesDir(), "sync_meta.json");
        this.S = new Object();
    }

    public C6956pr2(C2711a1 c2711a1, KM1 km1, C2659Zo1 c2659Zo1) {
        this.O = 10;
        C8128uE0 c8128uE0 = AbstractC7832t73.a;
        this.P = c2711a1;
        this.Q = km1;
        this.R = c2659Zo1;
        this.S = c8128uE0;
    }

    public C6956pr2(WU wu, I i, MW mw) {
        this.O = 11;
        this.P = wu;
        this.Q = mw;
        this.R = Og3.a(Reader.READ_DONE, 0, 6);
        this.S = new LS1(4);
        SD0 sd0 = (SD0) wu.i().N(Rg3.X);
        if (sd0 != null) {
            sd0.U(new C0317Da2(i, this));
        }
    }

    public C6956pr2(WorkDatabase workDatabase) {
        this.O = 0;
        this.P = workDatabase;
        this.Q = new MY(workDatabase, 2);
        this.R = new C6688or2(workDatabase, 0);
        this.S = new C6688or2(workDatabase, 1);
    }

    public C6956pr2(GV2 gv2, IV2 iv2, C5474kK1 c5474kK1) {
        this.O = 7;
        this.P = gv2;
        this.Q = "";
        this.R = iv2;
        this.S = c5474kK1;
    }

    public C6956pr2(Typeface typeface, C2623Zf1 c2623Zf1) {
        int i;
        int i2;
        this.O = 8;
        this.S = typeface;
        this.P = c2623Zf1;
        this.R = new C2892ag1(1024);
        int iA = c2623Zf1.a(6);
        if (iA != 0) {
            int i3 = iA + c2623Zf1.O;
            i = ((ByteBuffer) c2623Zf1.R).getInt(((ByteBuffer) c2623Zf1.R).getInt(i3) + i3);
        } else {
            i = 0;
        }
        this.Q = new char[i * 2];
        int iA2 = c2623Zf1.a(6);
        if (iA2 != 0) {
            int i4 = iA2 + c2623Zf1.O;
            i2 = ((ByteBuffer) c2623Zf1.R).getInt(((ByteBuffer) c2623Zf1.R).getInt(i4) + i4);
        } else {
            i2 = 0;
        }
        for (int i5 = 0; i5 < i2; i5++) {
            C4389gG2 c4389gG2 = new C4389gG2(this, i5);
            C2519Yf1 c2519Yf1C = c4389gG2.c();
            int iA3 = c2519Yf1C.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) c2519Yf1C.R).getInt(iA3 + c2519Yf1C.O) : 0, (char[]) this.Q, i5 * 2);
            Re3.b("invalid metadata codepoint length", c4389gG2.b() > 0);
            ((C2892ag1) this.R).a(c4389gG2, 0, c4389gG2.b() - 1);
        }
    }

    public C6956pr2(GF2 gf2, Z2 z2) {
        this.O = 2;
        this.P = gf2;
        this.Q = z2;
        this.R = gf2.a("maya");
        this.S = gf2.a("user");
    }

    public C6956pr2(InterfaceC0534Fd interfaceC0534Fd) {
        this.O = 12;
        this.P = interfaceC0534Fd;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C6956pr2(InterfaceC7165qe0 interfaceC7165qe0) {
        this(new C2659Zo1(interfaceC7165qe0, 11));
        this.O = 12;
    }

    public C6956pr2(ContentResolver contentResolver, Uri uri, ContentValues contentValues) {
        this.O = 6;
        this.P = contentResolver;
        this.Q = uri;
        this.R = contentValues;
        this.S = new Ki3(29, (byte) 0);
    }
}
