package defpackage;

import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: nE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6252nE {
    public final InterfaceC0139Bi0 a;
    public final InterfaceC0139Bi0 b;
    public boolean f;
    public C5911ly1 g;
    public int m;
    public final TreeMap c = new TreeMap();
    public final StringBuilder d = new StringBuilder();
    public String e = "";
    public String h = "";
    public String i = "";
    public int j = -1;
    public int k = -1;
    public int l = -1;

    public C6252nE(A1 a1, Q2 q2) {
        this.a = a1;
        this.b = q2;
    }

    public static String a(String str, JSONObject jSONObject) {
        return jSONObject.isNull(str) ? "" : jSONObject.optString(str);
    }
}
