package drodobyte.core.util

import java.io.InputStream

interface Doc {
    val path: String

    interface File : Doc {
        val stream: InputStream
    }

    interface Dir : Doc {
        val docs: List<Doc>
    }
}
