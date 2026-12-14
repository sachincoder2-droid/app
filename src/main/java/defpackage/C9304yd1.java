package defpackage;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: yd1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9304yd1 {
    public static final List b = AbstractC6820pM.i("application/pdf", "application/msword", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", "application/vnd.ms-excel", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", "application/vnd.ms-powerpoint", "application/vnd.openxmlformats-officedocument.presentationml.presentation", "text/plain");
    public static final List c = AbstractC6820pM.i("application/zip", "application/x-zip-compressed", "application/x-zip", "multipart/x-zip");
    public final Context a;

    public C9304yd1(Context context) {
        this.a = context;
    }

    public static C5911ly1 g(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        String strQ = AbstractC6552oM.Q(arrayList, " OR ", null, null, new BY0(), 30);
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add("%" + AbstractC8011tn2.r((String) it.next(), "%", "", false) + "%");
        }
        return new C5911ly1(AbstractC6079mb1.e("(", strQ, ")"), (String[]) arrayList2.toArray(new String[0]));
    }

    public final ArrayList a(EnumC8768wd1 enumC8768wd1, ArrayList arrayList, int i) {
        int iOrdinal = enumC8768wd1.ordinal();
        EnumC8768wd1 enumC8768wd2 = EnumC8768wd1.O;
        if (iOrdinal == 0) {
            return k(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, enumC8768wd2, arrayList, i);
        }
        EnumC8768wd1 enumC8768wd3 = EnumC8768wd1.P;
        if (iOrdinal == 1) {
            return k(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, enumC8768wd3, arrayList, i);
        }
        EnumC8768wd1 enumC8768wd4 = EnumC8768wd1.Q;
        if (iOrdinal == 2) {
            return k(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, enumC8768wd4, arrayList, i);
        }
        EnumC8768wd1 enumC8768wd5 = EnumC8768wd1.R;
        List list = b;
        if (iOrdinal == 3) {
            return i(list, enumC8768wd5, arrayList, i);
        }
        List list2 = c;
        if (iOrdinal == 4) {
            return i(list2, EnumC8768wd1.S, arrayList, i);
        }
        if (iOrdinal != 5) {
            throw new C6288nN();
        }
        return AbstractC6552oM.c0(i(AbstractC6552oM.c0(list2, list), enumC8768wd5, arrayList, i), AbstractC6552oM.c0(k(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, enumC8768wd4, arrayList, i), AbstractC6552oM.c0(k(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, enumC8768wd3, arrayList, i), k(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, enumC8768wd2, arrayList, i))));
    }

    public final List b(String str, EnumC8768wd1 enumC8768wd1, int i) {
        String string = AbstractC5868ln2.s0(str).toString();
        int i2 = AbstractC9316yf3.i(i, 1, 50);
        if (string.length() == 0) {
            return AbstractC6552oM.l0(AbstractC6552oM.k0(a(enumC8768wd1, null, i2), new C6793pF0(17)), i2);
        }
        List<String> listO = AbstractC0094Ax.o("\\s+", 0, string);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listO, 10));
        for (String str2 : listO) {
            arrayList.add(AbstractC5868ln2.n0(str2, '.', str2));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() >= 2) {
                arrayList2.add(obj);
            }
        }
        List<C9036xd1> listA = arrayList2.isEmpty() ? Q50.O : a(enumC8768wd1, arrayList2, 200);
        if (listA.isEmpty()) {
            listA = a(enumC8768wd1, null, 500);
        }
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(listA, 10));
        for (C9036xd1 c9036xd1 : listA) {
            String str3 = c9036xd1.a;
            arrayList3.add(new C5911ly1(c9036xd1, Float.valueOf(Z93.k(new C7131qW2(string, 7), AbstractC5868ln2.n0(str3, '.', str3)))));
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (((Number) ((C5911ly1) obj2).P).floatValue() >= 0.55f) {
                arrayList4.add(obj2);
            }
        }
        List listK0 = AbstractC6552oM.k0(arrayList4, new C0002Aa(new C6793pF0(16), 15));
        ArrayList arrayList5 = new ArrayList(AbstractC7088qM.r(listK0, 10));
        Iterator it = listK0.iterator();
        while (it.hasNext()) {
            arrayList5.add((C9036xd1) ((C5911ly1) it.next()).O);
        }
        return AbstractC6552oM.l0(arrayList5, i2);
    }

    public final C9036xd1 c(String str, EnumC8768wd1 enumC8768wd1) {
        return (C9036xd1) AbstractC6552oM.K(b(str, enumC8768wd1, 1));
    }

    public final boolean d() {
        return AbstractC4986iW.d(this.a, Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_IMAGES" : "android.permission.READ_EXTERNAL_STORAGE") == 0;
    }

    public final C9036xd1 e(String str) throws InterruptedException {
        Object nu1;
        Object nu2;
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0) {
            return null;
        }
        if (AbstractC8011tn2.u(string, "content://", false)) {
            return f(Uri.parse(string));
        }
        String strE = AbstractC6089md1.e(string);
        if (strE == null) {
            return null;
        }
        C9036xd1 c9036xd1L = l(strE);
        if (c9036xd1L != null) {
            return c9036xd1L;
        }
        try {
            nu1 = Boolean.valueOf(new File(strE).isFile());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        if (!((Boolean) nu1).booleanValue()) {
            return null;
        }
        final AtomicReference atomicReference = new AtomicReference();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        try {
            MediaScannerConnection.scanFile(this.a, new String[]{strE}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: vd1
                @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                public final void onScanCompleted(String str2, Uri uri) {
                    atomicReference.set(uri);
                    countDownLatch.countDown();
                }
            });
            nu2 = UG2.a;
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        if (OU1.a(nu2) != null) {
            return null;
        }
        countDownLatch.await(3000L, TimeUnit.MILLISECONDS);
        C9036xd1 c9036xd1L2 = l(strE);
        if (c9036xd1L2 != null) {
            return c9036xd1L2;
        }
        Uri uri = (Uri) atomicReference.get();
        if (uri != null) {
            return f(uri);
        }
        return null;
    }

    public final C9036xd1 f(Uri uri) {
        C9036xd1 c9036xd1;
        String str;
        Context context = this.a;
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_display_name", "mime_type"}, null, null, null);
            if (cursorQuery == null) {
                return null;
            }
            try {
                if (cursorQuery.moveToFirst()) {
                    String string = cursorQuery.getString(0);
                    if (string == null) {
                        string = "screenshot.png";
                    }
                    String str2 = string;
                    EnumC8768wd1 enumC8768wd1 = EnumC8768wd1.O;
                    String string2 = cursorQuery.getString(1);
                    if (string2 == null) {
                        String type = context.getContentResolver().getType(uri);
                        if (type == null) {
                            type = "image/*";
                        }
                        str = type;
                    } else {
                        str = string2;
                    }
                    c9036xd1 = new C9036xd1(str2, uri, enumC8768wd1, str, System.currentTimeMillis() / ((long) 1000));
                } else {
                    c9036xd1 = null;
                }
                AbstractC8254uh3.a(cursorQuery, null);
                return c9036xd1;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(cursorQuery, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C9036xd1 h(long j) {
        Uri uri;
        Throwable th;
        int columnIndex;
        String string;
        String string2;
        Uri uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        boolean z = Build.VERSION.SDK_INT >= 29;
        C3348cO0 c3348cO0 = new C3348cO0();
        c3348cO0.add("_id");
        c3348cO0.add("_display_name");
        c3348cO0.add("mime_type");
        c3348cO0.add("date_added");
        c3348cO0.add("bucket_display_name");
        if (z) {
            c3348cO0.add("relative_path");
        }
        try {
            uri = uri2;
            try {
                Cursor cursorQuery = this.a.getContentResolver().query(uri, (String[]) AbstractC6820pM.c(c3348cO0).toArray(new String[0]), "date_added >= ?", new String[]{String.valueOf(j)}, "date_added DESC");
                try {
                    if (cursorQuery != null) {
                        try {
                            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_id");
                            int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("_display_name");
                            int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("mime_type");
                            int columnIndexOrThrow4 = cursorQuery.getColumnIndexOrThrow("date_added");
                            int columnIndex2 = cursorQuery.getColumnIndex("bucket_display_name");
                            if (z) {
                                try {
                                    columnIndex = cursorQuery.getColumnIndex("relative_path");
                                } catch (Throwable th2) {
                                    th = th2;
                                    uri = null;
                                    try {
                                        throw th;
                                    } catch (Throwable th3) {
                                        AbstractC8254uh3.a(cursorQuery, th);
                                        throw th3;
                                    }
                                }
                            } else {
                                columnIndex = -1;
                            }
                            C9036xd1 c9036xd1 = null;
                            while (cursorQuery.moveToNext()) {
                                String string3 = cursorQuery.getString(columnIndexOrThrow2);
                                if (string3 != null) {
                                    Uri uriWithAppendedId = ContentUris.withAppendedId(uri2, cursorQuery.getLong(columnIndexOrThrow));
                                    EnumC8768wd1 enumC8768wd1 = EnumC8768wd1.O;
                                    String string4 = cursorQuery.getString(columnIndexOrThrow3);
                                    if (string4 == null) {
                                        string4 = "image/*";
                                    }
                                    C9036xd1 c9036xd2 = new C9036xd1(string3, uriWithAppendedId, enumC8768wd1, string4, cursorQuery.getLong(columnIndexOrThrow4));
                                    if (c9036xd1 == null) {
                                        c9036xd1 = c9036xd2;
                                    }
                                    String str = "";
                                    if (columnIndex2 < 0 || (string = cursorQuery.getString(columnIndex2)) == null) {
                                        string = "";
                                    }
                                    if (columnIndex >= 0 && (string2 = cursorQuery.getString(columnIndex)) != null) {
                                        str = string2;
                                    }
                                    if (AbstractC5868ln2.x(string, "screenshot", true) || AbstractC5868ln2.x(str, "screenshot", true) || AbstractC5868ln2.x(string3, "screenshot", true) || AbstractC5868ln2.x(string3, "screen_", true)) {
                                        AbstractC8254uh3.a(cursorQuery, null);
                                        return c9036xd2;
                                    }
                                }
                            }
                            AbstractC8254uh3.a(cursorQuery, null);
                            return c9036xd1;
                        } catch (Throwable th4) {
                            uri = null;
                            th = th4;
                        }
                    }
                    uri = null;
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
            }
        } catch (Exception unused3) {
            uri = null;
        }
        return uri;
    }

    public final ArrayList i(List list, EnumC8768wd1 enumC8768wd1, ArrayList arrayList, int i) {
        String[] strArr;
        ArrayList arrayList2 = new ArrayList();
        Uri contentUri = MediaStore.Files.getContentUri("external");
        String[] strArr2 = {"_id", "_display_name", "mime_type", "date_modified"};
        String strE = AbstractC6079mb1.e("(", AbstractC6552oM.Q(list, " OR ", null, null, C9557za1.n0, 30), ")");
        C5911ly1 c5911ly1G = g(arrayList);
        if (c5911ly1G != null) {
            StringBuilder sbI = AbstractC6079mb1.i(strE, " AND ");
            sbI.append(c5911ly1G.O);
            strE = sbI.toString();
        }
        try {
            Cursor cursorJ = j(contentUri, strArr2, strE, (String[]) AbstractC6552oM.c0((c5911ly1G == null || (strArr = (String[]) c5911ly1G.P) == null) ? Q50.O : AbstractC0450Ei.Q(strArr), list).toArray(new String[0]), i);
            if (cursorJ != null) {
                try {
                    int columnIndexOrThrow = cursorJ.getColumnIndexOrThrow("_id");
                    int columnIndexOrThrow2 = cursorJ.getColumnIndexOrThrow("_display_name");
                    int columnIndexOrThrow3 = cursorJ.getColumnIndexOrThrow("mime_type");
                    int columnIndexOrThrow4 = cursorJ.getColumnIndexOrThrow("date_modified");
                    while (cursorJ.moveToNext()) {
                        long j = cursorJ.getLong(columnIndexOrThrow);
                        String string = cursorJ.getString(columnIndexOrThrow2);
                        if (string != null) {
                            String string2 = cursorJ.getString(columnIndexOrThrow3);
                            if (string2 == null) {
                                string2 = "*/*";
                            }
                            String str = string2;
                            Uri uri = contentUri;
                            arrayList2.add(new C9036xd1(string, ContentUris.withAppendedId(contentUri, j), c.contains(str) ? EnumC8768wd1.S : enumC8768wd1, str, cursorJ.getLong(columnIndexOrThrow4)));
                            contentUri = uri;
                        }
                    }
                    AbstractC8254uh3.a(cursorJ, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC8254uh3.a(cursorJ, th);
                        throw th2;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return arrayList2;
    }

    public final Cursor j(Uri uri, String[] strArr, String str, String[] strArr2, int i) {
        int i2 = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i2 < 30) {
            return context.getContentResolver().query(uri, strArr, str, strArr2, AbstractC6494o8.j("date_modified DESC LIMIT ", i));
        }
        Bundle bundle = new Bundle();
        if (str != null) {
            bundle.putString("android:query-arg-sql-selection", str);
        }
        if (strArr2 != null) {
            bundle.putStringArray("android:query-arg-sql-selection-args", strArr2);
        }
        bundle.putStringArray("android:query-arg-sort-columns", new String[]{"date_modified"});
        bundle.putInt("android:query-arg-sort-direction", 1);
        bundle.putInt("android:query-arg-limit", i);
        return context.getContentResolver().query(uri, strArr, bundle, null);
    }

    public final ArrayList k(Uri uri, EnumC8768wd1 enumC8768wd1, ArrayList arrayList, int i) {
        String str;
        ArrayList arrayList2 = new ArrayList();
        String[] strArr = {"_id", "_display_name", "mime_type", "date_modified"};
        C5911ly1 c5911ly1G = g(arrayList);
        if (c5911ly1G != null) {
            try {
                str = (String) c5911ly1G.O;
            } catch (Exception unused) {
            }
        } else {
            str = null;
        }
        Cursor cursorJ = j(uri, strArr, str, c5911ly1G != null ? (String[]) c5911ly1G.P : null, i);
        if (cursorJ != null) {
            try {
                int columnIndexOrThrow = cursorJ.getColumnIndexOrThrow("_id");
                int columnIndexOrThrow2 = cursorJ.getColumnIndexOrThrow("_display_name");
                int columnIndexOrThrow3 = cursorJ.getColumnIndexOrThrow("mime_type");
                int columnIndexOrThrow4 = cursorJ.getColumnIndexOrThrow("date_modified");
                while (cursorJ.moveToNext()) {
                    long j = cursorJ.getLong(columnIndexOrThrow);
                    String string = cursorJ.getString(columnIndexOrThrow2);
                    if (string != null) {
                        Uri uriWithAppendedId = ContentUris.withAppendedId(uri, j);
                        String string2 = cursorJ.getString(columnIndexOrThrow3);
                        if (string2 == null) {
                            string2 = "*/*";
                        }
                        arrayList2.add(new C9036xd1(string, uriWithAppendedId, enumC8768wd1, string2, cursorJ.getLong(columnIndexOrThrow4)));
                    }
                }
                AbstractC8254uh3.a(cursorJ, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(cursorJ, th);
                    throw th2;
                }
            }
        }
        return arrayList2;
    }

    public final C9036xd1 l(String str) {
        C5911ly1 c5911ly1;
        C9036xd1 c9036xd1;
        try {
            Uri contentUri = MediaStore.Files.getContentUri("external");
            Cursor cursorQuery = this.a.getContentResolver().query(contentUri, new String[]{"_id", "_display_name", "mime_type", "media_type", "date_modified"}, "_data=?", new String[]{str}, null);
            if (cursorQuery == null) {
                return null;
            }
            try {
                if (cursorQuery.moveToFirst()) {
                    long j = cursorQuery.getLong(0);
                    String string = cursorQuery.getString(1);
                    if (string == null) {
                        string = AbstractC5868ln2.j0(str, '/', str);
                    }
                    String string2 = cursorQuery.getString(2);
                    if (string2 == null) {
                        string2 = AbstractC6089md1.d(string);
                    }
                    int i = cursorQuery.getInt(3);
                    if (i == 1) {
                        c5911ly1 = new C5911ly1(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, EnumC8768wd1.O);
                    } else if (i != 2) {
                        c5911ly1 = i != 3 ? new C5911ly1(contentUri, EnumC8768wd1.R) : new C5911ly1(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, EnumC8768wd1.P);
                    } else {
                        c5911ly1 = new C5911ly1(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, EnumC8768wd1.Q);
                    }
                    c9036xd1 = new C9036xd1(string, ContentUris.withAppendedId((Uri) c5911ly1.O, j), (EnumC8768wd1) c5911ly1.P, string2, cursorQuery.getLong(4));
                } else {
                    c9036xd1 = null;
                }
                AbstractC8254uh3.a(cursorQuery, null);
                return c9036xd1;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(cursorQuery, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }
}
