package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class R00 {
    public static final LQ1 a = new LQ1("[^\\p{L}\\p{N}\\p{M}]+");
    public static final Map b = PU0.g(new C5911ly1("excel", Collections.singleton("xlsx")), new C5911ly1("xlsx", Collections.singleton("xlsx")), new C5911ly1("sheet", Collections.singleton("xlsx")), new C5911ly1("spreadsheet", Collections.singleton("xlsx")), new C5911ly1("word", Collections.singleton("docx")), new C5911ly1("docx", Collections.singleton("docx")), new C5911ly1("ppt", Collections.singleton("pptx")), new C5911ly1("pptx", Collections.singleton("pptx")), new C5911ly1("powerpoint", Collections.singleton("pptx")), new C5911ly1("presentation", Collections.singleton("pptx")), new C5911ly1("slides", Collections.singleton("pptx")), new C5911ly1("slide", Collections.singleton("pptx")), new C5911ly1("pdf", Collections.singleton("pdf")), new C5911ly1("txt", Collections.singleton("txt")), new C5911ly1("text", B52.i("txt", "csv")), new C5911ly1("csv", Collections.singleton("csv")));
    public static final Set c = B52.i("wo", "woh", "vo", "voh", "wala", "wali", "wale", "vala", "vali", "vale", "ye", "yeh", "is", "us", "usi", "isi", "iss", "uss", "wahi", "vahi", "yahi", "same", "mera", "meri", "mere", "apna", "apni", "apne", "hamara", "hamari", "ka", "ki", "ke", "ko", "me", "mein", "mai", "se", "pe", "par", "jo", "aur", "and", "abhi", "just", "now", "last", "latest", "recent", "newest", "new", "naya", "nayi", "naye", "pichla", "pichli", "pichhla", "pichhli", "previous", "pehle", "pahle", "banaya", "banayi", "banaye", "bana", "banai", "made", "created", "make", "wrote", "likha", "likhi", "tumne", "tune", "maine", "you", "i", "the", "a", "an", "that", "this", "my", "of", "one", "document", "documents", "doc", "file", "files");
    public static final Map d = PU0.g(new C5911ly1("resume", "resume"), new C5911ly1("cv", "resume"), new C5911ly1("biodata", "resume"), new C5911ly1("rezume", "resume"));

    public static ArrayList a(String str) {
        List listH = a.h(0, str.toLowerCase(Locale.ROOT));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listH) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
