package ru.dahl.messenger.wall.data.serializer;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.Serializer;
import com.google.protobuf.InvalidProtocolBufferException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.wall.data.entity.PostsList;

/* JADX INFO: compiled from: PostsListSerializer.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class PostsListSerializer implements Serializer {
    public static final PostsListSerializer INSTANCE = new PostsListSerializer();
    private static final PostsList defaultValue;

    private PostsListSerializer() {
    }

    @Override // androidx.datastore.core.Serializer
    public /* bridge */ /* synthetic */ Object writeTo(Object obj, OutputStream outputStream, Continuation continuation) {
        return writeTo((PostsList) obj, outputStream, (Continuation<? super Unit>) continuation);
    }

    static {
        PostsList defaultInstance = PostsList.getDefaultInstance();
        Intrinsics.checkNotNullExpressionValue(defaultInstance, "getDefaultInstance(...)");
        defaultValue = defaultInstance;
    }

    @Override // androidx.datastore.core.Serializer
    public PostsList getDefaultValue() {
        return defaultValue;
    }

    @Override // androidx.datastore.core.Serializer
    public Object readFrom(InputStream inputStream, Continuation<? super PostsList> continuation) throws IOException {
        try {
            PostsList from = PostsList.parseFrom(inputStream);
            Intrinsics.checkNotNullExpressionValue(from, "parseFrom(...)");
            return from;
        } catch (InvalidProtocolBufferException e) {
            throw new CorruptionException("Cannot read proto.", e);
        }
    }

    public Object writeTo(PostsList postsList, OutputStream outputStream, Continuation<? super Unit> continuation) throws IOException {
        postsList.writeTo(outputStream);
        return Unit.INSTANCE;
    }
}
