package defpackage;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class Y03 {
    public static final C6876pa a = new C6876pa(2);

    public static HY a() {
        return new HY(1.0f, 1.0f);
    }

    public static C5062in b(Context context, C8890x5 c8890x5) {
        Cursor cursorQuery;
        PackageManager packageManager = context.getPackageManager();
        Resources resources = context.getResources();
        String str = (String) c8890x5.b;
        int i = 0;
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(str, 0);
        if (providerInfoResolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException(AbstractC1329Mu.h("No package found for authority: ", str));
        }
        String str2 = providerInfoResolveContentProvider.packageName;
        String str3 = (String) c8890x5.c;
        if (!str2.equals(str3)) {
            throw new PackageManager.NameNotFoundException(AbstractC1258Mc0.j("Found content provider ", str, ", but package was not ", str3));
        }
        Signature[] signatureArr = packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures;
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        C6876pa c6876pa = a;
        Collections.sort(arrayList, c6876pa);
        List listG = (List) c8890x5.e;
        if (listG == null) {
            listG = AbstractC8646w93.g(resources, 0);
        }
        int i2 = 0;
        loop1: while (true) {
            cursorQuery = null;
            if (i2 >= listG.size()) {
                providerInfoResolveContentProvider = null;
                break;
            }
            ArrayList arrayList2 = new ArrayList((Collection) listG.get(i2));
            Collections.sort(arrayList2, c6876pa);
            if (arrayList.size() == arrayList2.size()) {
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        break loop1;
                    }
                    if (!Arrays.equals((byte[]) arrayList.get(i3), (byte[]) arrayList2.get(i3))) {
                        break;
                    }
                    i3++;
                }
            }
            i2++;
        }
        int i4 = 1;
        if (providerInfoResolveContentProvider == null) {
            return new C5062in(i4, cursorQuery);
        }
        String str4 = providerInfoResolveContentProvider.authority;
        ArrayList arrayList3 = new ArrayList();
        Uri uriBuild = new Uri.Builder().scheme("content").authority(str4).build();
        Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str4).appendPath("file").build();
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
        try {
            String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            String[] strArr2 = {(String) c8890x5.d};
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                try {
                    cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, strArr, "query = ?", strArr2, null, null);
                } catch (RemoteException unused) {
                }
            }
            if (cursorQuery != null && cursorQuery.getCount() > 0) {
                int columnIndex = cursorQuery.getColumnIndex("result_code");
                arrayList3 = new ArrayList();
                int columnIndex2 = cursorQuery.getColumnIndex("_id");
                int columnIndex3 = cursorQuery.getColumnIndex("file_id");
                int columnIndex4 = cursorQuery.getColumnIndex("font_ttc_index");
                int columnIndex5 = cursorQuery.getColumnIndex("font_weight");
                int columnIndex6 = cursorQuery.getColumnIndex("font_italic");
                while (cursorQuery.moveToNext()) {
                    arrayList3.add(new C2002Tg0(columnIndex3 == -1 ? ContentUris.withAppendedId(uriBuild, cursorQuery.getLong(columnIndex2)) : ContentUris.withAppendedId(uriBuild2, cursorQuery.getLong(columnIndex3)), columnIndex4 != -1 ? cursorQuery.getInt(columnIndex4) : 0, columnIndex5 != -1 ? cursorQuery.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursorQuery.getInt(columnIndex6) == 1, columnIndex != -1 ? cursorQuery.getInt(columnIndex) : 0));
                }
            }
            return new C5062in(i, (C2002Tg0[]) arrayList3.toArray(new C2002Tg0[0]));
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                contentProviderClientAcquireUnstableContentProviderClient.close();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        if (r1.equals("document") == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        if (r1.equals("video") == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
    
        if (r1.equals("photo") == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        if (r1.equals("music") == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004e, code lost:
    
        if (r1.equals("image") == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0058, code lost:
    
        if (r1.equals("audio") == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0062, code lost:
    
        if (r1.equals("song") == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006e, code lost:
    
        if (r1.equals("file") == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0077, code lost:
    
        if (r1.equals("clip") == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0084, code lost:
    
        if (r1.equals("zip") == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008d, code lost:
    
        if (r1.equals("pic") == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0096, code lost:
    
        if (r1.equals("pdf") == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x009f, code lost:
    
        if (r1.equals("doc") == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ab, code lost:
    
        if (r1.equals("picture") == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b7, code lost:
    
        if (r1.equals("archive") == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:?, code lost:
    
        return defpackage.EnumC8768wd1.Q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:?, code lost:
    
        return defpackage.EnumC8768wd1.P;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
    
        return defpackage.EnumC8768wd1.R;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
    
        return defpackage.EnumC8768wd1.O;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:?, code lost:
    
        return defpackage.EnumC8768wd1.S;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.EnumC8768wd1 c(java.lang.String r1) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.Y03.c(java.lang.String):wd1");
    }

    public static C2632Zh2 d(String str) {
        Integer numJ;
        String strR = AbstractC8011tn2.r(AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT), ".", ":", false);
        C6869pY0 c6869pY0A = AbstractC3697dg3.a(Pattern.compile("^(\\d{1,2})(?::(\\d{1,2}))?\\s*(am|pm)?$").matcher(strR), 0, strR);
        if (c6869pY0A != null && (numJ = AbstractC7743sn2.j(10, (String) ((C6333nY0) c6869pY0A.a()).get(1))) != null) {
            int iIntValue = numJ.intValue();
            Integer numJ2 = AbstractC7743sn2.j(10, (String) ((C6333nY0) c6869pY0A.a()).get(2));
            int iIntValue2 = numJ2 != null ? numJ2.intValue() : 0;
            String str2 = (String) ((C6333nY0) c6869pY0A.a()).get(3);
            if (AbstractC2894ag3.b(str2, "pm") && iIntValue < 12) {
                iIntValue += 12;
            }
            int i = (AbstractC2894ag3.b(str2, "am") && iIntValue == 12) ? 0 : iIntValue;
            if (i >= 0 && i < 24 && iIntValue2 >= 0 && iIntValue2 < 60) {
                return new C2632Zh2(i, iIntValue2);
            }
        }
        return null;
    }
}
