<c:forEach var="book" items="${books}">
    <p>${book.title} - ${book.author.name}</p>
</c:forEach>