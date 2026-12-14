package defpackage;

import android.content.Context;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class CB0 implements InterfaceC3035bC2 {
    public final Context a;
    public final BB0 b;
    public final List c = Collections.singletonList("instagram_reels");

    public CB0(Context context) {
        this.a = context;
        this.b = new BB0(context);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.c;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:82:0x0137  */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0039, code lost:
    
        if (r8.equals("auto_off") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0061, code lost:
    
        if (r8.equals("autoscroll") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0089, code lost:
    
        if (r8.equals("prev") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c9, code lost:
    
        if (r8.equals("back") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d2, code lost:
    
        if (r8.equals("auto") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00db, code lost:
    
        if (r8.equals("auto_scroll_off") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e2, code lost:
    
        return r6.b(false, true, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00e9, code lost:
    
        if (r8.equals("auto_on") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0101, code lost:
    
        if (r8.equals("auto_scroll") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0025, code lost:
    
        if (r8.equals("skip_ads") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0108, code lost:
    
        return r6.b(true, true, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x010f, code lost:
    
        if (r8.equals("previous") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0112, code lost:
    
        r8 = defpackage.EnumC9245yP1.P;
        r6.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x011f, code lost:
    
        return r6.z(defpackage.BB0.y(r8), r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0126, code lost:
    
        if (r8.equals("skip_ads_on") == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x013d, code lost:
    
        defpackage.C4428gQ1.a.g(r1, true);
        r8 = new org.json.JSONObject();
        r8.put("success", true);
        r8.put("message", "Ad skip ON — Reels me jo bhi ad wali reel aayegi, main use turant aage badha dungi. Ye hamesha chalu rahega, jab tak aap band na karo.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x014f, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002f, code lost:
    
        if (r8.equals("auto_scroll_on") == false) goto L79;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.InterfaceC3035bC2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(java.lang.String r8, org.json.JSONObject r9, defpackage.InterfaceC4174fU r10) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 410
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.CB0.b(java.lang.String, org.json.JSONObject, fU):java.lang.Object");
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return Collections.singletonList(C7854tC2.a("instagram_reels"));
    }
}
