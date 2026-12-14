package defpackage;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public final class DS2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Serializable S;
    public LinkedHashSet T;
    public LinkedHashSet U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ String X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DS2(String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.X = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((DS2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        DS2 ds2 = new DS2(this.X, interfaceC4174fU);
        ds2.W = obj;
        return ds2;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c7 A[Catch: all -> 0x00e7, TryCatch #0 {all -> 0x00e7, blocks: (B:31:0x00bc, B:33:0x00c7, B:34:0x00cc, B:36:0x00d2, B:37:0x00dc, B:39:0x00e2), top: B:50:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00d2 A[Catch: all -> 0x00e7, LOOP:1: B:35:0x00d0->B:36:0x00d2, LOOP_END, TryCatch #0 {all -> 0x00e7, blocks: (B:31:0x00bc, B:33:0x00c7, B:34:0x00cc, B:36:0x00d2, B:37:0x00dc, B:39:0x00e2), top: B:50:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e2 A[Catch: all -> 0x00e7, TRY_LEAVE, TryCatch #0 {all -> 0x00e7, blocks: (B:31:0x00bc, B:33:0x00c7, B:34:0x00cc, B:36:0x00d2, B:37:0x00dc, B:39:0x00e2), top: B:50:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f0 A[SYNTHETIC] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws UnsupportedEncodingException {
        WU wu;
        String strEncode;
        LinkedHashSet linkedHashSet;
        LinkedHashSet linkedHashSet2;
        LinkedHashSet linkedHashSet3;
        LinkedHashSet linkedHashSet4;
        String str;
        JSONArray jSONArrayOptJSONArray;
        int length;
        ArrayList arrayList;
        XU xu = XU.O;
        int i = this.V;
        if (i != 0) {
            if (i == 1) {
                linkedHashSet = this.U;
                linkedHashSet2 = this.T;
                strEncode = (String) this.S;
                wu = (WU) this.W;
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                linkedHashSet3 = this.T;
                linkedHashSet4 = (LinkedHashSet) this.S;
                Gg3.i(obj);
            }
            str = (String) obj;
            if (str != null) {
                try {
                    jSONArrayOptJSONArray = new JSONArray(str).optJSONArray(1);
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = new JSONArray();
                    }
                    length = jSONArrayOptJSONArray.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        linkedHashSet4.add(jSONArrayOptJSONArray.optString(i2));
                    }
                    if (jSONArrayOptJSONArray.length() > 0) {
                        linkedHashSet3.add("DuckDuckGo");
                    }
                } catch (Throwable unused) {
                }
            }
            arrayList = new ArrayList();
            for (Object obj2 : linkedHashSet4) {
                if (!AbstractC8011tn2.o((String) obj2)) {
                    arrayList.add(obj2);
                }
            }
            return new C5911ly1(arrayList, linkedHashSet3);
        }
        Gg3.i(obj);
        wu = (WU) this.W;
        strEncode = URLEncoder.encode(this.X, "UTF-8");
        LinkedHashSet linkedHashSet5 = new LinkedHashSet();
        linkedHashSet = new LinkedHashSet();
        FS2 fs2 = FS2.a;
        String strH = AbstractC1329Mu.h("https://suggestqueries.google.com/complete/search?client=firefox&hl=en&gl=in&q=", strEncode);
        this.W = wu;
        this.S = strEncode;
        this.T = linkedHashSet5;
        this.U = linkedHashSet;
        this.V = 1;
        Object objD = fs2.d(strH, this);
        if (objD == xu) {
            return xu;
        }
        linkedHashSet2 = linkedHashSet5;
        obj = objD;
        String str2 = (String) obj;
        if (str2 != null) {
            try {
                JSONArray jSONArrayOptJSONArray2 = new JSONArray(str2).optJSONArray(1);
                if (jSONArrayOptJSONArray2 == null) {
                    jSONArrayOptJSONArray2 = new JSONArray();
                }
                int length2 = jSONArrayOptJSONArray2.length();
                for (int i3 = 0; i3 < length2; i3++) {
                    linkedHashSet2.add(jSONArrayOptJSONArray2.optString(i3));
                }
                if (jSONArrayOptJSONArray2.length() > 0) {
                    linkedHashSet.add("Google");
                }
            } catch (Throwable unused2) {
            }
        }
        FS2 fs3 = FS2.a;
        String strE = AbstractC6079mb1.e("https://duckduckgo.com/ac/?q=", strEncode, "&type=list");
        this.W = wu;
        this.S = linkedHashSet2;
        this.T = linkedHashSet;
        this.U = null;
        this.V = 2;
        obj = fs3.d(strE, this);
        if (obj == xu) {
            return xu;
        }
        linkedHashSet3 = linkedHashSet;
        linkedHashSet4 = linkedHashSet2;
        str = (String) obj;
        if (str != null) {
            jSONArrayOptJSONArray = new JSONArray(str).optJSONArray(1);
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            length = jSONArrayOptJSONArray.length();
            while (i2 < length) {
                linkedHashSet4.add(jSONArrayOptJSONArray.optString(i2));
            }
            if (jSONArrayOptJSONArray.length() > 0) {
                linkedHashSet3.add("DuckDuckGo");
            }
        }
        arrayList = new ArrayList();
        while (r1.hasNext()) {
            if (!AbstractC8011tn2.o((String) obj2)) {
                arrayList.add(obj2);
            }
        }
        return new C5911ly1(arrayList, linkedHashSet3);
    }
}
